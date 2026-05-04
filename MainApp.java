import java.io.*;

public class MainApp {
    public static void main(String[] args) {
        String filename = "library_data.ser";

        System.out.println("=== Lab 2: Java Serialization API ===");
        System.out.println("--- 1. Creating objects ---");
        
        Book book = new Book("The Witcher", "Andrzej Sapkowski");
        Reader reader = new Reader("Oleksandr Voronkov", 9999); // 9999 is transient!
        LendingRecord record = new LendingRecord("The Witcher", "Oleksandr Voronkov");

        System.out.println(book);
        System.out.println(reader);
        System.out.println(record);

        // СЕРИАЛИЗАЦИЯ (Сохранение в файл)
        System.out.println("\n--- 2. Serializing objects to file: " + filename + " ---");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(book);
            oos.writeObject(reader);
            oos.writeObject(record);
            System.out.println("SUCCESS: Objects saved to disk.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // ДЕСЕРИАЛИЗАЦИЯ (Чтение из файла)
        System.out.println("\n--- 3. Deserializing objects from file ---");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Book loadedBook = (Book) ois.readObject();
            Reader loadedReader = (Reader) ois.readObject();
            LendingRecord loadedRecord = (LendingRecord) ois.readObject();

            System.out.println("Loaded " + loadedBook);
            
            // Обрати внимание: PIN код сбросится в 0, так как поле было transient
            System.out.println("Loaded " + loadedReader + "  <-- NOTICE: PIN is 0 because of 'transient'!");
            
            System.out.println("Loaded " + loadedRecord);
            System.out.println("\nSUCCESS: All objects restored completely.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

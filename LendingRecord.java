import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.IOException;

// Способ 3: Externalizable. Мы полностью контролируем процесс чтения/записи
public class LendingRecord implements Externalizable {
    private String bookTitle;
    private String readerName;

    // Для Externalizable ОБЯЗАТЕЛЕН пустой public конструктор!
    public LendingRecord() {}

    public LendingRecord(String bookTitle, String readerName) {
        this.bookTitle = bookTitle;
        this.readerName = readerName;
    }

    // Ручная запись данных в поток
    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(bookTitle);
        out.writeUTF(readerName);
    }

    // Ручное чтение данных из потока
    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        bookTitle = in.readUTF();
        readerName = in.readUTF();
    }

    @Override
    public String toString() {
        return "Lending Record: '" + bookTitle + "' is issued to " + readerName;
    }
}

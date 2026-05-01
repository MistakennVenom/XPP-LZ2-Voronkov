import java.io.Serializable;

// Способ 1: Обычная сериализация. Всё сохраняется "из коробки"
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book: '" + title + "' by " + author;
    }
}

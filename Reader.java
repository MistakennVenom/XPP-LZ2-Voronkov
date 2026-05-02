import java.io.Serializable;

// Способ 2: Сериализация с полем transient (не сохраняется в файл)
public class Reader implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    
    // transient означает, что это поле не будет записано в файл!
    // При десериализации оно станет равным 0.
    private transient int secretSessionPin;

    public Reader(String name, int secretSessionPin) {
        this.name = name;
        this.secretSessionPin = secretSessionPin;
    }

    @Override
    public String toString() {
        return "Reader: " + name + " (Session PIN: " + secretSessionPin + ")";
    }
}

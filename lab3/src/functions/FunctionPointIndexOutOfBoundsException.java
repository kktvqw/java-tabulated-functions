package functions;

public class FunctionPointIndexOutOfBoundsException extends IndexOutOfBoundsException {
    public FunctionPointIndexOutOfBoundsException() {
        super(); // Вызов конструктора IndexOutOfBoundsException() без параметров
    }

    public FunctionPointIndexOutOfBoundsException(String message) {
        super(message);
    }
}
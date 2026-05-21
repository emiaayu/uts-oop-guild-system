// Custom Exception untuk menangani agent yang mati
public class DeadAgentException extends Exception {

    // Constructor menerima pesan error
    public DeadAgentException(String message) {
        super(message);
    }
}
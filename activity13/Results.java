package activity13;

public class Result<T> {
    private T data;             // The actual object being returned
    private String message;     // Status message (e.g., "Success")
    private boolean isSuccess;  // Flag indicating if operation worked

    public Result(T data, String message, boolean isSuccess) {
        this.data = data;
        this.message = message;
        this.isSuccess = isSuccess;
    }

    // Standard Getters
    public T getData() { return data; }
    public String getMessage() { return message; }
    public boolean isSuccess() { return isSuccess; }

    public void display() {
        System.out.println("Status: " + (isSuccess ? "SUCCESS" : "FAILED"));
        System.out.println("Message: " + message);
        if (data != null) {
            System.out.println("Data Detail: " + data.toString());
        }
    }
}
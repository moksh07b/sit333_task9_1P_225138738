package sit707_week9;

public class ChatMessageService {

    public static String validateMessage(
            String studentId,
            String taskId,
            String message) {

        // Student ID validation
        if (studentId == null || studentId.trim().isEmpty()) {
            return "FAIL";
        }

        // Task ID validation
        if (taskId == null || taskId.trim().isEmpty()) {
            return "FAIL";
        }

        // Message validation
        if (message == null || message.trim().isEmpty()) {
            return "FAIL";
        }

        // Message length validation
        if (message.length() > 250) {
            return "FAIL";
        }

        // Banned words validation
        String lowerMessage = message.toLowerCase();

        if (lowerMessage.contains("spam") || lowerMessage.contains("abuse") || lowerMessage.contains("badword")) {
            return "FAIL";
        }

        return "SUCCESS";
    }
}
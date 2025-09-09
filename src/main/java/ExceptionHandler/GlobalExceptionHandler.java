package ExceptionHandler;

import Mail.MailUtil;

public class GlobalExceptionHandler {
    public static void handle(Throwable t) {
        StringBuilder sb = new StringBuilder();
        sb.append("Exception: ").append(t.toString()).append("\n");

        for (StackTraceElement element : t.getStackTrace()) {
            sb.append("\tat ").append(element.toString()).append("\n");
        }

        MailUtil.sendErrorEmail("Java Exception", sb.toString());
    }
}

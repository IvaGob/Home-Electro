package Mail;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class MailUtil {
    public static void sendErrorEmail(String subject, String messageBody) {
        final String username = "dacko7462@gmail.com";  // Ваша пошта
        final String password = "uyjs dogz ecms vtud";     // Пароль додатку

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse("ivan.diachko.oi.2023@lpnu.ua")); // Отримувач
            message.setSubject(subject);
            message.setText(messageBody);

            Transport.send(message);
        } catch (MessagingException e) {
            System.out.println("Щось пішло не так!");
            e.printStackTrace();
        }
    }
}

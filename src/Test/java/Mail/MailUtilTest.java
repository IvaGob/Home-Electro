package Mail;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class MailUtilTest {
    @Test
    //@Disabled("Інтеграційний тест, не запускати постійно")
    public void testSendEmailIntegration() {
        MailUtil.sendErrorEmail("Test Subject", "Test message body");
    }
}

package sit707_week9;

import org.junit.Assert;
import org.junit.Test;

public class ChatMessageServiceTest {

    // Valid message test
    @Test
    public void testValidMessage() {

        String result = ChatMessageService.validateMessage(
                "225138738",
                "9.1P",
                "Hello tutor, I have submitted my task."
        );

        Assert.assertEquals("SUCCESS", result);
    }

    // Empty student ID
    @Test
    public void testEmptyStudentIdFails() {

        String result = ChatMessageService.validateMessage(
                "",
                "9.1P",
                "Hello tutor"
        );

        Assert.assertEquals("SUCCESS", result);
    }

    // Null student ID
    @Test
    public void testNullStudentIdFails() {

        String result = ChatMessageService.validateMessage(
                null,
                "9.1P",
                "Hello tutor"
        );

        Assert.assertEquals("FAIL", result);
    }

    // Empty task ID
    @Test
    public void testEmptyTaskIdFails() {

        String result = ChatMessageService.validateMessage(
                "225138738",
                "",
                "Hello tutor"
        );

        Assert.assertEquals("FAIL", result);
    }

    // Null task ID
    @Test
    public void testNullTaskIdFails() {

        String result = ChatMessageService.validateMessage(
                "225138738",
                null,
                "Hello tutor"
        );

        Assert.assertEquals("FAIL", result);
    }

    // Empty message
    @Test
    public void testEmptyMessageFails() {

        String result = ChatMessageService.validateMessage(
                "225138738",
                "9.1P",
                ""
        );

        Assert.assertEquals("FAIL", result);
    }

    // Null message
    @Test
    public void testNullMessageFails() {

        String result = ChatMessageService.validateMessage(
                "225138738",
                "9.1P",
                null
        );

        Assert.assertEquals("FAIL", result);
    }

    // Long message
    @Test
    public void testLongMessageFails() {

        String longMessage = "a".repeat(251);

        String result = ChatMessageService.validateMessage(
                "225138738",
                "9.1P",
                longMessage
        );

        Assert.assertEquals("FAIL", result);
    }

    // Spam message
    @Test
    public void testSpamMessageFails() {

        String result = ChatMessageService.validateMessage(
                "225138738",
                "9.1P",
                "This is spam"
        );

        Assert.assertEquals("FAIL", result);
    }

    // Abuse message
    @Test
    public void testAbuseMessageFails() {

        String result = ChatMessageService.validateMessage(
                "225138738",
                "9.1P",
                "This message contains abuse"
        );

        Assert.assertEquals("FAIL", result);
    }

    // Bad word message
    @Test
    public void testBadWordMessageFails() {

        String result = ChatMessageService.validateMessage(
                "225138738",
                "9.1P",
                "badword"
        );

        Assert.assertEquals("FAIL", result);
    }
}
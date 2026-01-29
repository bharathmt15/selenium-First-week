import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CodeTest {

    @Test
    void bharath() {
        Code code = new Code();
        Assertions.assertEquals(30, code.addition(10, 20));
        Assertions.assertEquals(8, code.subtraction(20,12));
        Assertions.assertEquals(0, code.division(5,10));
        Assertions.assertEquals(50, code.multiply(5,10));
    }
}

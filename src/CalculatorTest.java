import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
	@Test
	public void testAdd() {
		Calculator C= new Calculator();
		int result= C.add(3, 4);
		assertEquals(7, result);
	}
	@Test
	public void testMultiply() {
		Calculator C= new Calculator();
		int result= C.multiply(3, 4);
		assertEquals(12, result);
	}
	@Test
	public void testCelcius() {
		Calculator C= new Calculator();
		double result= C.temperatureCelcius(30.23);
		assertEquals(86.44, result,23);
	}
}

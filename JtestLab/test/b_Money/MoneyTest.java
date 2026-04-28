package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class MoneyTest {
	Currency SEK, DKK, NOK, EUR;
	Money SEK100, EUR10, SEK200, EUR20, SEK0, EUR0, SEKn100;
	
	@Before
	public void setUp() throws Exception {
		SEK = new Currency("SEK", 0.15);
		DKK = new Currency("DKK", 0.20);
		EUR = new Currency("EUR", 1.5);
		SEK100 = new Money(10000, SEK);
		EUR10 = new Money(1000, EUR);
		SEK200 = new Money(20000, SEK);
		EUR20 = new Money(2000, EUR);
		SEK0 = new Money(0, SEK);
		EUR0 = new Money(0, EUR);
		SEKn100 = new Money(-10000, SEK);
	}

	@Test
	public void testGetAmount() {
		//kiểm tra xem giá trị amount có đúng không
	    assertEquals(10000, SEK100.getAmount());
	}

	@Test
	public void testGetCurrency() {
		//kiểm tra giá trị có đúng ko
	    assertEquals(SEK, SEK100.getCurrency());
	}

	@Test
	public void testToString() {
		//kiểm tra chuổi có giống nhau không
	    assertEquals("10000 SEK", SEK100.toString());
	}

	@Test
	public void testGlobalValue() {
		//kiểm tra tỷ lệ quy đổi
	    // 10000 * 0.15 = 1500
	    assertEquals(1500, SEK100.universalValue());
	}

	@Test
	public void testEqualsMoney() {
		//kiem tra quy đổi song có bằng kko ?
	    assertTrue(SEK100.equals(EUR10));
	}

	@Test
	public void testAdd() {
	    Money result = SEK100.add(SEK100);
	    assertEquals(20000, result.getAmount());
	}

	@Test
	public void testSub() {
		//20000 - 10000 = 10000 SEK100 = new Money(10000, SEK);
	    Money result = SEK200.sub(SEK100);
	    assertEquals(10000, result.getAmount());
	}

	@Test
	public void testIsZero() {
		//kiem tra có = 0 hay không 
	    assertTrue(SEK0.isZero());
	    assertFalse(SEK100.isZero());
	}

	@Test
	public void testNegate() {
		//lấy giá trị đối lập 10000 và -10000
	    Money result = SEK100.negate();
	    assertEquals((-10000), result.getAmount());
	}

	@Test
	public void testCompareTo() {
	    assertTrue(SEK200.compareTo(SEK100) > 0);
	    assertTrue(SEK100.compareTo(SEK200) < 0);
	    assertEquals(0, SEK100.compareTo(EUR10));
	}
}

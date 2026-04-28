package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class CurrencyTest {
	Currency SEK, DKK, NOK, EUR;
	
	@Before
	public void setUp() throws Exception {
		/* Setup currencies with exchange rates */
		SEK = new Currency("SEK", 0.15);
		DKK = new Currency("DKK", 0.20);
		EUR = new Currency("EUR", 1.5);
	}

	@Test
	public void testGetName() {
		//lấy tên 
	    assertEquals("SEK", SEK.getName());
	}

	@Test
	public void testGetRate() {
		//kiểm tra rate = nhau ko
	    assertEquals((Double)0.15, SEK.getRate());
	}

	@Test
	public void testSetRate() {
		//cài rate = 0.25
	    SEK.setRate(0.25);
	    assertEquals((Double)0.25, SEK.getRate());
	}

	@Test
	public void testGlobalValue() {
	    // 1000 * 0.15 = 150
	    assertEquals(150, SEK.universalValue(1000));
	}

	@Test
	public void testValueInThisCurrency() {
		// từ UER quy đổi sang SEK
	    // EUR: 1000 * 1.5 = 1500 universal
	    // SEK: 1500 / 0.15 = 10000
	    assertEquals(10000, SEK.valueInThisCurrency(1000, EUR));
	}
}

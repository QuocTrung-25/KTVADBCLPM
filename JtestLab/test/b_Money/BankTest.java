package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class BankTest {
	Currency SEK, DKK;
	Bank SweBank, Nordea, DanskeBank;
	
	@Before
	public void setUp() throws Exception {
		DKK = new Currency("DKK", 0.20);
		SEK = new Currency("SEK", 0.15);
		SweBank = new Bank("SweBank", SEK);
		Nordea = new Bank("Nordea", SEK);
		DanskeBank = new Bank("DanskeBank", DKK);
		SweBank.openAccount("Ulrika");
		SweBank.openAccount("Bob");
		Nordea.openAccount("Bob");
		DanskeBank.openAccount("Gertrud");
	}
	@Test
	public void testGetName() {
	    assertEquals("SweBank", SweBank.getName());
	}

	@Test
	public void testGetCurrency() {
	    assertEquals(SEK, SweBank.getCurrency());
	}

	@Test
	public void testOpenAccount() throws Exception {
	    SweBank.openAccount("Alice");
	    // nếu không exception là pass
	    assertTrue(true);
	}

	@Test
	public void testDeposit() throws AccountDoesNotExistException {
	    SweBank.deposit("Ulrika", new Money(5000, SEK));
	    assertEquals(5000, SweBank.getBalance("Ulrika"));
	}

	@Test
	public void testWithdraw() throws AccountDoesNotExistException {
		// nạp 10000 rút 3000 
	    SweBank.deposit("Bob", new Money(10000, SEK));
	    SweBank.withdraw("Bob", new Money(3000, SEK));

	    assertEquals(7000, SweBank.getBalance("Bob"));
	}
	@Test
	public void testGetBalance() throws AccountDoesNotExistException {
	    SweBank.deposit("Ulrika", new Money(7000, SEK));
	    assertEquals(7000, SweBank.getBalance("Ulrika"));
	}

	@Test
	public void testTransfer() throws AccountDoesNotExistException {
	    SweBank.deposit("Ulrika", new Money(10000, SEK));

	    SweBank.transfer(
	            "Ulrika",
	            "Bob",
	            new Money(3000, SEK)
	    );

	    assertEquals(7000, (int)SweBank.getBalance("Ulrika"));
	    assertEquals(3000, (int)SweBank.getBalance("Bob"));
	}
	@Test
	public void testTransferDifferentBank() throws AccountDoesNotExistException {
	    SweBank.deposit("Bob", new Money(8000, SEK));

	    SweBank.transfer(
	            "Bob",
	            Nordea,
	            "Bob",
	            new Money(2000, SEK)
	    );

	    assertEquals(6000, (int) SweBank.getBalance("Bob"));
	    assertEquals(2000, (int) Nordea.getBalance("Bob"));
	}
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException {
	    SweBank.deposit("Ulrika", new Money(10000, SEK));

	    SweBank.addTimedPayment(
	            "Ulrika",
	            "rent",
	            2,
	            0,
	            new Money(1000, SEK),
	            Nordea,
	            "Bob"
	    );

	    SweBank.tick();
	    assertEquals(1000, Nordea.getBalance("Bob"));
	    assertEquals(9000, SweBank.getBalance("Ulrika"));
	}
	@Test
	public void testRemoveTimedPayment() 
	        throws AccountDoesNotExistException, TimedPaymentDoesNotExistException {

	    // nạp tiền cho tài khoản gửi
	    SweBank.deposit("Ulrika", new Money(10000, SEK));

	    // thêm timed payment với payid = "rent"
	    SweBank.addTimedPayment(
	            "Ulrika",
	            "rent",
	            2,
	            0,
	            new Money(1000, SEK),
	            Nordea,
	            "Bob"
	    );

	    // xóa timed payment
	    SweBank.removeTimedPayment("Ulrika", "rent");

	    // gọi tick sau khi đã xóa
	    SweBank.tick();

	    // Bob vẫn phải = 0 vì payment đã bị xóa
	    assertEquals(0, Nordea.getBalance("Bob"));

	    // Ulrika vẫn giữ nguyên tiền
	    assertEquals(10000, SweBank.getBalance("Ulrika"));
	}
}

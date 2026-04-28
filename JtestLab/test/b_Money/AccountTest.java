package b_Money;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class AccountTest {
	Currency SEK, DKK;
	Bank Nordea;
	Bank DanskeBank;
	Bank SweBank;
	Account testAccount;
	
	@Before
	public void setUp() throws Exception {
		SEK = new Currency("SEK", 0.15);
		SweBank = new Bank("SweBank", SEK);
		SweBank.openAccount("Alice");
		testAccount = new Account("Hans", SEK);
		testAccount.deposit(new Money(10000000, SEK));

		SweBank.deposit("Alice", new Money(1000000, SEK));
	}
	@Test
	public void testAddRemoveTimedPayment() throws TimedPaymentDoesNotExistException {
		// Thêm một thanh toán định kỳ id là "TP1"
		testAccount.addTimedPayment("TP1", 10, 5, new Money(100, SEK), SweBank, "Ulrika");
		assertTrue("Thanh toán TP1 phải tồn tại sau khi thêm", testAccount.timedPaymentExists("TP1"));
		
		// Xóa thanh toán định kỳ
		testAccount.removeTimedPayment("TP1");
		assertFalse("Thanh toán TP1 không được tồn tại sau khi xóa", testAccount.timedPaymentExists("TP1"));
	}
	
	/**
	 * Test quá trình thực hiện thanh toán tự động (Timed Payment)
	 */
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException {
		// Thiết lập: Chuyển 1000 SEK cho Alice mỗi 2 tick, bắt đầu ngay lập tức (next=0)
		Money amountToTransfer = new Money(1000, SEK);
		testAccount.addTimedPayment("Rent", 2, 0, amountToTransfer, SweBank, "Alice");
		
		int initialBalance = testAccount.getBalance().getAmount();
		
		// Kích hoạt thời gian trôi qua. 
		// Lưu ý: Trong Account.java của bạn, hàm tick() đang gọi tp.tick() 2 lần
		testAccount.tick();
		
		// Kiểm tra số dư của testAccount phải bị trừ đi
		assertEquals("Số dư phải giảm sau khi thực hiện thanh toán định kỳ", 
				(initialBalance - 1000), 
				testAccount.getBalance().getAmount());
	}

	/**
	 * Test chức năng nạp và rút tiền trực tiếp
	 */
	@Test
	public void testAddWithdraw() {
		int initialBalance = testAccount.getBalance().getAmount();
		Money amount = new Money(5000, SEK);
		
		//Test nạp tiền
		testAccount.deposit(amount);
		assertEquals("Số dư không khớp sau khi nạp", 
			(initialBalance + 5000), 
				testAccount.getBalance().getAmount());
		
		// Test rút tiền
		testAccount.withdraw(amount);
		assertEquals("Số dư không khớp sau khi rút", initialBalance, testAccount.getBalance().getAmount());
	}
	
	/**
	 * Test lấy số dư tài khoản
	 */
	@Test
	public void testGetBalance() {
		// Kiểm tra số dư ban đầu được thiết lập trong setUp (10,000,000)
		assertEquals("Số dư lấy ra không chính xác", 
				10000000, 
				testAccount.getBalance().getAmount());
	}
}

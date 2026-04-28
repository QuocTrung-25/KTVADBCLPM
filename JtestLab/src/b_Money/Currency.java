package b_Money;

public class Currency {
	private String name;
	private Double rate;
	
	/**
	 * New Currency
	 */
	Currency (String name, Double rate) {
		this.name = name;
		this.rate = rate;
	}

	/** * Chuyển đổi số tiền từ đơn vị này sang đơn vị "universal".
	 * Công thức: số tiền * tỷ giá
	 */
	public int universalValue(int amount) {
		// Dùng Math.round để tránh sai số khi nhân với số thực Double
		return (int) Math.round(amount * rate);
	}

	/** Get the name of this Currency. */
	public String getName() {
		return name;
	}
	
	/** Get the rate of this Currency. */
	public Double getRate() {
		return rate;
	}
	
	/** Set the rate of this currency. */
	public void setRate(Double rate) {
		this.rate = rate;
	}
	
	/** * Chuyển đổi số tiền từ một loại tiền tệ khác sang loại tiền tệ này.
	 * Quy trình: (Tiền ngoại tệ * Tỷ giá ngoại tệ) / Tỷ giá hiện tại
	 */
	public int valueInThisCurrency(int amount, Currency othercurrency) {
		// Bước 1: Đổi ngoại tệ sang universal
		int universal = othercurrency.universalValue(amount);
		// Bước 2: Đổi từ universal sang đơn vị hiện tại (chia cho rate của chính nó)
		return (int) Math.round(universal / this.rate);
	}
}
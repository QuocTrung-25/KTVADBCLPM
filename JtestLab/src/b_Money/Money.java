package b_Money;

public class Money implements Comparable {
	private int amount;
	private Currency currency;

	Money (int amount, Currency currency) {
		this.amount = amount;
		this.currency = currency;
	}
	
	public int getAmount() {
		return amount;
	}
	
	public Currency getCurrency() {
		return currency;
	}
	
	public String toString() {
		
		return (amount ) + " " + currency.getName();
	}
	
	public int universalValue() {
		return currency.universalValue(amount);
	}
	
	// Dùng boolean (kiểu nguyên sơ) thay vì Boolean (Object)
	public boolean equals(Money other) {
		return this.universalValue() == other.universalValue();
	}
	
	public Money add(Money other) {
		// Quy đổi tiền 'other' về cùng loại với tiền hiện tại rồi cộng 
		int addedAmount = this.amount + this.currency.valueInThisCurrency(other.getAmount(), other.getCurrency());
		return new Money(addedAmount, this.currency);
	}

	public Money sub(Money other) {
		// Quy đổi tiền 'other' về cùng loại với tiền hiện tại rồi trừ
		int subtractedAmount = this.amount - this.currency.valueInThisCurrency(other.getAmount(), other.getCurrency());
		return new Money(subtractedAmount, this.currency);
	}
	
	public boolean isZero() {
		return this.amount == 0;
	}

	public Money negate() {
		return new Money(-this.amount, this.currency);
	}
	
	public int compareTo(Object other) {
		// Ép kiểu Object sang Money để so sánh
		Money otherMoney = (Money) other;
		int thisVal = this.universalValue();
		int otherVal = otherMoney.universalValue();
		if (thisVal < otherVal) return -1;
		if (thisVal > otherVal) return 1;
		return 0;
	}
}
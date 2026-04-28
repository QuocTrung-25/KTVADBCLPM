package b_Money;

import java.util.Hashtable;

public class Bank {
    private Hashtable<String, Account> accountlist = new Hashtable<String, Account>();
    private String name;
    private Currency currency;

    Bank(String name, Currency currency) {
        this.name = name;
        this.currency = currency;
    }

    public String getName() {
        return name;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void openAccount(String accountid) throws AccountExistsException {
        if (accountlist.containsKey(accountid)) {
            throw new AccountExistsException();
        } else {
            accountlist.put(accountid, new Account(accountid, currency));
        }
    }

    public void deposit(String accountid, Money money) throws AccountDoesNotExistException {
    	//Bug nếu tài khoản tồn tại thì bắn ra ngoại lệ (testDoposit tìm ra bug)
        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        } else {
            Account account = accountlist.get(accountid);
            account.deposit(money);
        }
    }

    public void withdraw(String accountid, Money money) throws AccountDoesNotExistException {
    	//account.deposit(money); withdraw là rút tiền chứ ko phải doposit 
    	//(testWithdraw tìm ra bug)
        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        } else {
            Account account = accountlist.get(accountid);
            account.withdraw(money);
        }
    }

    public int getBalance(String accountid) throws AccountDoesNotExistException {
        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        } else {
            return accountlist.get(accountid).getBalance().getAmount();
        }
    }

    public void transfer(String fromaccount, Bank tobank, String toaccount, Money amount)
            throws AccountDoesNotExistException {

        if (!accountlist.containsKey(fromaccount)
                || !tobank.accountlist.containsKey(toaccount)) {
            throw new AccountDoesNotExistException();
        } else {
            accountlist.get(fromaccount).withdraw(amount);
            tobank.accountlist.get(toaccount).deposit(amount);
        }
    }

    public void transfer(String fromaccount, String toaccount, Money amount)
    //chuyển tiền là toaccount chứ ko phải là fromaccount
    //tìm ra bug nhờ hàm testTransfer()
            throws AccountDoesNotExistException {
        transfer(fromaccount, this, toaccount, amount);
    }
    public void addTimedPayment(String accountid, String payid, Integer interval,
            Integer next, Money amount, Bank tobank, String toaccount)
            throws AccountDoesNotExistException {
//thiếu truongf hợp tài khoản gởi hoặc tài khoản nhận ko tồn tại 
    	//hàm timg ra lỗi addTimedPayment
        if (!accountlist.containsKey(accountid)
                || !tobank.accountlist.containsKey(toaccount)) {
            throw new AccountDoesNotExistException();
        } else {
            Account account = accountlist.get(accountid);
            account.addTimedPayment(payid, interval, next, amount, tobank, toaccount);
        }
    }


    public void removeTimedPayment(String accountid, String id) throws AccountDoesNotExistException, TimedPaymentDoesNotExistException {
        // thiếu kiểm tra tài khoản có tồn tại trong ngân hàng không
    	//thiếu kiểm tra đã có timepayment chưa
        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        }
        
        Account account = accountlist.get(accountid);
        
        account.removeTimedPayment(id);
    }


	public void tick() {
        for (Account account : accountlist.values()) {
            account.tick();
        }
    }
}
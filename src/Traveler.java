import java.util.*;

public class Traveler extends Person{
    private int travelerId;
    private static int count=1;
    private double balance;
    private long passportNum;
    private Account account;

    public Traveler(String name, String phone, double balance, long passportNum, Account account) {
        super(name,phone);
        this.travelerId=count;
        this.balance = balance;
        this.passportNum = passportNum;
        this.account = account;
        count++;
    }
    public void refund(double refundAmount){
        balance=balance+ refundAmount ;
    }

    public void deductBalance(double amount) {
        balance -= amount;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    @Override
    public String getName() {
        return super.getName();
    }

    public int getTravelerId() {
        return travelerId;
    }

    public void setTravelerId(int travelerId) {
        this.travelerId = travelerId;
    }

    @Override
    public String getPhoneNum() {
        return super.getPhoneNum();
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public long getPassportNum() {
        return passportNum;
    }

    public void setPassportNum(long passportNum) {
        this.passportNum = passportNum;
    }

}

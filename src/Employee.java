public class Employee extends Person {
    private String jobTitle;
    private Account account;
//    private String name;
//    private  String phoneNum;

    public Employee( String name,String phoneNum,String jobTitle,Account account) {
        super(name,phoneNum);
//        this.name= name;
//        this.phoneNum= phoneNum;
        this.jobTitle = jobTitle;
        this.account = account;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

//    public Account getAccount() {
//        return account;
//    }
//
//    public void setAccount(Account account) {
//        this.account = account;
//    }

//    @Override
//    public String getEmail() {
//        return null;
//    }
}

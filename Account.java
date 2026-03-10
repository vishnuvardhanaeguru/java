public class Account {
    private int acc_no;
    private String holder_name;
    private double balance;

    Account() {
        acc_no=111111;
        holder_name="Abdul";
        balance=99999;
    }
    public Account(String holder_name) {
        this.acc_no = 12345;
        this.holder_name = holder_name;
        this.balance = 999999;
    }

    public Account(int acc_no, String holder_name) {
        this.acc_no = acc_no;
        this.holder_name = holder_name;
        this.balance = 999999;
        }

    public Account(int acc_no, String holder_name, double balance) {
        this.acc_no = acc_no;
        this.holder_name = holder_name;
        this.balance = balance;
    }
    void display(){
        System.out.println(acc_no+", "+holder_name+", "+balance+"\n");
    }
    public static void main(String[] args) {
        Account ac=new Account();
        Account ac1=new Account("vishnu");
        Account ac2=new Account(123456,"babu");
        Account ac3=new Account(123543,"uma",234567);
        ac.display();
        ac1.display();
        ac2.display();
        ac3.display();
    }
}

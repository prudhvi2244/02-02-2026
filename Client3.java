public class Client3 {

    public static void main(String[] args) {

        Bank bank=new Bank();

        bank.setCid(10);
        bank.setBalance(9000.333);

        System.out.println("Customer ID :"+bank.getCid());
        System.out.println("Customer Bank Balance :"+bank.getBalance());


    }
}

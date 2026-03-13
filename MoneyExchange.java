import java.util.Scanner;

public class MoneyExchange {
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);

        System.out.print("Please choose either Japanese Yen or Vietnamese Dong (Y or D): ");
        char currency = sc.next().toUpperCase().charAt(0); 

        System.out.print("Please Enter your money: ");
        double money = sc.nextDouble();

        final double RATE_VIETNAM = 0.0012; 
        final double RATE_JAPAN = 0.20;
        double baht;

        if (currency == 'Y') {
            baht = money * RATE_JAPAN;
            System.out.println(baht + " BAHT\n" + money + " YEN");
        } 
        else if (currency == 'D') {
            baht = money * RATE_VIETNAM;
            System.out.println(baht + " BAHT\n" + money + " DONG");
        } 
        else {
            System.out.println("Invalid Currency Choice");
        }
       
        }
    }
}
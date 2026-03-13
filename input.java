import java.util.Scanner;

public class input{ 
    public static void main(static[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Please Enter Number : ");
        int number = sc.nextInt();



        sc.close();

        Hello greet = new Hello();
        greet.greeting();
        greet.greetingVietnam();
        //greet.greetingThailand();
        greet.greetingLao();
        String resultJapan = greet.greetingJapan();
        IO.print(resultJapan);

    }
}
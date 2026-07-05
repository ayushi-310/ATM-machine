package programming;
import java.util.Scanner;

public class mainclass {
    public static void main(String[] args) {
        atminterface atm = new atmimple();
        int atmnumber = 123456;
        int atmpin = 123;
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to ATM Machine");

        System.out.print("Enter ATM Number: ");
        int enteredAtmNumber = sc.nextInt();

        System.out.print("Enter ATM Pin: ");
        int enteredAtmPin = sc.nextInt();

        if(enteredAtmNumber == atmnumber && enteredAtmPin == atmpin) {
             while(true){
                System.out.println("1.View Available Balance\n2.Withdraw Amount\n3.Deposit Amount\n4.View Ministatement\n5.Exit");
                System.out.println("Enter Choice : ");
                int ch=sc.nextInt();
                if(ch==1){
                    atm.viewBalance();

                }
                else if(ch==2){
                    System.out.println("Enter amount to withdraw ");
                    double withdrawAmount=sc.nextDouble();
                    atm.withdrawAmount(withdrawAmount);

                }
                else if(ch==3){
                    System.out.println("Enter Amount to Deposit :");
                    double depositAmount=sc.nextDouble();//5000
                    atm.depositAmount(depositAmount);


                }
                else if(ch==4){
                    atm.viewMiniStatement();

                }
                else if(ch==5){
                    System.out.println("Collect your ATM Card\n Thank you for using ATM Machine!!");
                    System.exit(0);
                }
                else
                {
                    System.out.println("Please enter correct choice");
                }
            }
        }
        else {
            System.out.println("Incorrect ATM Number or Pin.");
            
        }
        System.exit(0);
            sc.close();


    }
}

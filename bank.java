package banking;

import java.util.Scanner;

public class bank{

       static  Scanner scanner=new Scanner(System.in);


    public
       static void main(String[] args){

        
        //variables

        double balance =0;
        boolean isRunning =true;
        int choice;

        while (isRunning) {

            //display menu
        
        System.out.println("***************");
        System.out.println("BANKING PROGRSM");
        System.out.println("***************");
        System.out.println("1. Show balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. DoubleTheBalance");
        System.out.println("5. Exit");
        System.out.println("***************");

        //get the process for user choice 

        System.out.print("Enter your choice(1-5):");
        choice=scanner.nextInt();

        switch(choice){
            case 1 -> showBalance(balance);
            case 2 -> balance+=deposit();
            case 3 -> balance-=Withdraw(balance);
            case 4 -> balance+=balance;
            case 5 -> isRunning= false;
            default -> System.out.println("Invalid Choice");


                
                
        }

            
        }
         
        System.out.println("***************");
        System.out.println("HISASHIBURIDANA");
         System.out.println("***************");




        
        scanner.close();
    }

        //show balance using method
        static void showBalance(double balance){
             System.out.println("***************");
            System.out.printf("$%.2f\n",balance);
        }
        // show deposit using method
        static double deposit(){
            double amount;
            System.out.print("Enter an amount to be deposited:");
            amount=scanner.nextDouble();
            if(amount<0){
                System.out.println("Amount can't be negative");
               return 0;  
            }
           
        else{
            return amount;
        }
        }

        //withdraw using method
        static double Withdraw(double balance){
            double amount;
            System.out.print("Enter the amount to be withdraw:");
            amount=scanner.nextDouble();

            if (amount>balance) {
                System.out.println("Insufficient fund");
                return 0;
            }
            else if (amount<0) {
                System.out.println("Amount can't be negative");
                return 0;

            }
          else{
            return amount;
          }


        }
          

      
        }

    

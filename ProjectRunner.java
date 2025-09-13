package StockAccountManagementSystem;

import java.io.IOException;
import java.util.Scanner;

public class ProjectRunner {
    public static void main(String[] args) throws IOException{
        boolean exit = false;
        int iAns; String sAns;
        Scanner scn = new Scanner(System.in);
        String fm = "C:\\Users\\chukw\\ChukwuJavaProjects\\ChukwuProjects\\src\\StockAccountManagementSystem\\bank_transaction_history.txt";
        String am = "C:\\Users\\chukw\\ChukwuJavaProjects\\ChukwuProjects\\src\\StockAccountManagementSystem\\transaction_history.txt";
        BankAccount bankAcc = new BankAccount(fm);
        StockAccount stockAcc = new StockAccount(am, bankAcc);
        print("Welcome to the Account Management System");
        while(!exit){
            print("Please select an account to access:\n\t\t1. Stock Portfolio Account\n\t\t2. Bank Account\n\t\t3. Exit\nOption: ");
            iAns = scn.nextInt();
            if(iAns ==1){
                //This is stock Account stuff
                boolean staM = true;
                while(staM) {
                    print("Please select an option:\n\t\t" +
                            "1. Display the price for a stock symbol\n\t\t" +
                            "2. Display the current portfolio\n\t\t" +
                            "3. Buy shares\n\t\t" +
                            "4. Sell shares\n\t\t" +
                            "5. View a graph for the portfolio value\n\t\t" +
                            "6. View Transaction History\n\t\t" +
                            "7. Return to previous menu\nOption: ");
                    iAns = scn.nextInt();
                    if(iAns == 1){
                        print("Please enter the stock symbol: ");
                        sAns = scn.next();
                        print("Company Symbol\t"+ "Price per share\n" + sAns + "\t\t" + StockAccount.getStockPrice(sAns));
                    }else if(iAns == 2){
                        stockAcc.displayCurrentPortfolio();
                    }else if(iAns == 3){
                        print("Please enter the stock symbol you wish to purchase: ");
                        String stk = scn.next();
                        print("Please enter the number of shares: ");
                        int num = scn.nextInt();
                        print("Please enter the maximum amount you are willing to pay per share: ");
                        int max = scn.nextInt();
                        stockAcc.buyShare(stk, num, max);
                    }else if(iAns == 4){
                        print("Please enter the stock symbol you wish to sell: ");
                        String stk = scn.next();
                        print("Please enter the number of shares: ");
                        int num = scn.nextInt();
                        print("Please enter the minimum amount you are willing to sell your share: ");
                        int max = scn.nextInt();
                        stockAcc.sellShare(stk, num, max);
                    }else if(iAns == 5){
                        stockAcc.graphPortfolio();
                    }else if(iAns == 6){
                        stockAcc.viewTransactionHistory(false);
                    }else if(iAns == 7){
                        staM = false;
                    }else{
                        print("invalid entry");
                    }
                }
            }else if(iAns ==2){
            // this is bank account stuff
                boolean baM = true;
                while(baM){
                    print("Please select an option:\n\t\t" +
                            "1. View account balance\n\t\t" +
                            "2. Deposit money\n\t\t" +
                            "3. Withdraw money\n\t\t" +
                            "4. Print out history\n\t\t" +
                            "5. Return to previous menu\nOption: ");
                    iAns = scn.nextInt();
                    if(iAns == 1){
                        bankAcc.viewAccountBalance();
                    }else if(iAns == 2){
                        print("Please select the amount you wish to deposit: ");
                        int mon = scn.nextInt();
                        bankAcc.depositMoney(mon);
                    }else if(iAns == 3){
                        print("Please select the amount you wish to withdraw: ");
                        int mon = scn.nextInt();
                        bankAcc.withdrawMoney(mon);
                    }else if(iAns == 4){
                        bankAcc.printHistory();
                    }else if(iAns == 5){
                        baM = false;
                    }else{
                        print("invalid entry");
                    }

                }

            }else if(iAns ==3){
                exit=true;
            }else {
                print("invalid entry");
            }

        }
        //When user exits program ends
        print("Thank you for using my Software! Goodbye");

    }
    private static void print(String pPrint){
        System.out.println(pPrint);
    }
}

package StockAccountManagementSystem;

import java.io.*;
import java.time.Instant;

public class BankAccount extends Account{
    String transactionFilePath;
    private double balance = 10_000;
    public BankAccount(String pTransactionFilePath){
        transactionFilePath = pTransactionFilePath;
        File f = new File(transactionFilePath);
        if(!f.exists()) {
            try (Writer t = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(transactionFilePath), "utf-8"))) {
                t.write("Event\t\t" + "Amount\t\t" + "Date\t\t" + "Current Balance");
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void viewAccountBalance(){
        System.out.println("Your balance is: "+balance);
    }
    public void depositMoney(double money){
        balance += money;
        try (Writer writer = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(transactionFilePath, true), "utf-8"))) {
            writer.append("\nDeposit\t\t"+money+"\t\t"+ (Instant.now().toString()).substring(0,10)+"\t\t"+balance);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void withdrawMoney(double money){
        balance -= money;
        try (Writer writer = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(transactionFilePath, true), "utf-8"))) {
            writer.append("\nWithdraw\t"+money+"\t\t"+ (Instant.now().toString()).substring(0,9)+"\t\t"+balance);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void printHistory(){
        String encoding = "Cp1250";
        File file = new File(transactionFilePath);

        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), encoding))) {
                String line = null;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("file doesn't exist");
        }
    }
    public double getBalance(){
        return balance;
    }

}

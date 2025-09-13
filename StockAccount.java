package StockAccountManagementSystem;

import java.io.*;



import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;

public class StockAccount extends Account{
    ArrayList<Node> portfolio = new ArrayList<Node>();
    String stockTransactionFilePath;
    BankAccount bankAcc;
    public StockAccount(String pStockTransactionFilePath, BankAccount pBankAcc){
        stockTransactionFilePath = pStockTransactionFilePath;
        bankAcc = pBankAcc;

        File f = new File(stockTransactionFilePath);
        if(!f.exists()) {
            try (Writer t = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(stockTransactionFilePath), "utf-8"))) {
                t.write("Event\t\t" + "Company Symbol\t\t" + "Number\t\t" + "Price per share\t\t" + "Total Value\t\t" + "Time");
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }else{

            //1viewTransactionHistory(true); //prepare portfolio from transactions.
        }
    }
    public void storeAccountInfo(){

    }
    public double getStockInformation(String stock){
        return 7;
    }
    public void readAccountInfo(){

    }
    public void logStockTransactionHistory(){

    }
    public void displayCurrentPortfolio(){
        System.out.println("Cash Balance = " + bankAcc.getBalance());
        System.out.println("Company Symbol\t\t"+"Number\t\t"+"Price per share\t\t"+"Total value");
        for(int i=0; i< portfolio.size(); i++){
            if(portfolio.get(i).getSide().equals("BUY")) {
                System.out.println(portfolio.get(i).toStringPortfolio());
            }
        }
    }
    public void buyShare(String symbol, int qty, double price){

        try {
            double mktPrice = this.getStockPrice(symbol);
            if(mktPrice <= 0|| qty<= 0 || price <0 || price < mktPrice){
                System.out.println("Invalid request for " + symbol + ", Quantity: " + qty + ", Buying Price: " + price + ", Market Price: " + mktPrice);
                return;
            }

            if(bankAcc.getBalance() < (mktPrice*qty)) {
                System.out.println("Insufficient Funds, Balance: " + bankAcc.getBalance() + ", Needed for transaction: " + (mktPrice*qty));
                return;
            }
            Node node = getNode(symbol);
            if(node==null) {
                node = new Node("BUY", symbol, qty);
                portfolio.add(node);
            }else{
                node.addQty(qty);
            }
            bankAcc.withdrawMoney(mktPrice*qty);

            try (Writer writer = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(stockTransactionFilePath, true), "utf-8"))) {
                writer.append("\nBUY\t\t\t" + symbol + "\t\t\t\t" + qty + "\t\t\t" + mktPrice + "\t\t\t\t" + (mktPrice*qty) + "\t\t\t" + new Date());
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("You have purchased " + qty+ " shares of " + symbol + " at " + mktPrice + " each for a total of $" + (mktPrice*qty));
            displayCurrentPortfolio();


        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    public void sellShare(String symbol, int qty, double price){
        try {
            double mktPrice = this.getStockPrice(symbol);
            if(mktPrice <= 0|| qty<= 0 || price <0 || price > mktPrice){
                System.out.println("Invalid request for " + symbol + ", Quantity: " + qty + ", Buying Price: " + price + ", Market Price: " + mktPrice);
                return;
            }


            Node node = null;
            for (Node sym : portfolio){
                if(sym.getStockSymbol().equals(symbol)){
                    if(sym.getQty()<qty) {
                        System.out.println("Insufficient Stock in portfolio");
                        return;
                    }
                    sym.reduceQty(qty);
                    node = sym;
                    if(sym.getQty()==0){
                        portfolio.remove(sym);
                    }
                    break;
                }
            }
            if(node==null){
                System.out.println("No Stock in portfolio");
                return;
            }
            try (Writer writer = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(stockTransactionFilePath, true), "utf-8"))) {
                writer.append("\nSELL\t\t" + symbol + "\t\t\t\t" + qty + "\t\t\t" + mktPrice + "\t\t\t\t" + (mktPrice*qty) + "\t\t\t" + new Date());
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
            bankAcc.depositMoney(mktPrice*qty);


            System.out.println("You have sold " + qty + " shares of " + symbol + " at " + mktPrice + " each for a total of $"+ (mktPrice*qty));


            displayCurrentPortfolio();


        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void graphPortfolio(){
        int ct = 0;
        for(Node n : portfolio){
            System.out.println(n.getStockSymbol());
            for(int i=0;i<n.getQty()*n.getPricePerShare()/100;i++){
                System.out.print("_");
            }
            System.out.print("|");
            System.out.println();
        }
    }
    public void viewTransactionHistory(boolean createPortfolio){
        String encoding = "Cp1250";
        File file = new File(stockTransactionFilePath);

        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), encoding))) {
                String line = null;
                int num =0;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                    if (num>0 && createPortfolio){
                        //setTran(line);
                    }
                    num++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("file doesn't exist");
        }


    }
    private void setTran(String tran){
        System.out.println("setTran "+ tran);
        //tran="BUY\t\t\tGOOG\t\t\t\t10\t\t\t122.87";
        String[] arr = tran.split("\t");
        int idx =0;
        String side=null;
        String symbol=null;
        int qty = 0;
        for (int i=0; i<arr.length; i++){
            System.out.println(" idx="+idx + " "+i +  " " + arr[i]);
            if(i==0 || arr[i].length()<=1 || arr[i] == "\t"){
                continue;
            }
            if(idx==0){//side
                idx++;
                side = arr[i];
                System.out.println(i+" side= "+arr[i]);
                continue;
            }
            if( idx ==1){
                symbol = arr[i];
                System.out.println(i+" symbol= "+arr[i]);
                idx++;
                continue;
            }
            if( idx ==2){
                System.out.println(i+" qty= "+Integer.parseInt(arr[i]));
                idx++;
                if(side=="BUY"){
                    this.buyShare(symbol, Integer.parseInt(arr[i]), 0 );
                }else{
                    this.sellShare(symbol, Integer.parseInt(arr[i]), 100000 );
                }
                return;
            }
        }
    }
    public static double getStockPrice(String symbol) throws IOException {
        try{
            URL url = new URL("https://cloud.iexapis.com/stable/stock/"+symbol+"/quote/latestPrice?token=pk_17753105cb5643929ba852b442e982bb");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            StringBuilder response = new StringBuilder();

            while ((line = reader.readLine()) != null){
                response.append(line);
            }
            reader.close();
            conn.disconnect();

            return Double.parseDouble(response.toString());
        }catch(IOException e){
            e.printStackTrace();
        }
        return -1;

    }
    private Node getNode(String symbol){
        for (Node sym : portfolio){
            if(sym.getStockSymbol().equals(symbol)){
                return sym;
            }
        }
        return null;
    }
}

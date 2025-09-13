package StockAccountManagementSystem;
import java.io.IOException;
import java.util.Date;
public class Node {

    private String side;
    private String stockSymbol;
    private int qty;
    private Date transactionDate;
    private double pricePerShare;



    public Node(String pSide, String pStockSymbol, int pQty){
        side = pSide;
        stockSymbol = pStockSymbol;
        qty = pQty;
        transactionDate = new Date();
        try {
            pricePerShare = StockAccount.getStockPrice(stockSymbol);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public String getSide(){
        return side;
    }
    public String getStockSymbol(){
        return stockSymbol;
    }
    public int getQty(){
        return qty;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }
    public double getPricePerShare(){
        return pricePerShare;
    }
    public String toString(){
        return side +" " + stockSymbol + "  "+ qty + " shares @ " +pricePerShare +" TotalVal =" + (qty*pricePerShare);
    }
    public String toStringPortfolio(){
        return stockSymbol + "\t\t\t\t"+ qty + "\t\t\t" +pricePerShare +"\t\t\t\t" + (qty*pricePerShare);
    }
    public void reduceQty(int i){
        qty-=i;
    }
    public void addQty(int i){
        qty+=i;
    }
}

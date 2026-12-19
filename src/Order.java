public class Order{
    int id;
    String symbol;
    Side side;
    int quantity;
    double price;

    public Order(int id, String symbol, Side side, int quantity, double price){
        this.id = id;
        this.symbol = symbol;
        this.side = side;
        this.quantity = quantity;
        this.price = price;
    }
    enum Side{
        BUY,
        SELL
    }
}

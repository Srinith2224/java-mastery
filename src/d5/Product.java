package d5;

public class Product {
    private final String name;
    private int price;
    private int stock;

    Product(String name, int price, int stock){
        if(name==null || name.isEmpty()){
            throw new IllegalArgumentException("Invalid name");
        }
        if(price<=0){
            throw new IllegalArgumentException("Invalid price");
        }
        if(stock<0){
            throw new IllegalArgumentException("Invalid stock");
        }
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    Product(String name,int price){
        this(name,price,0);
    }

    String getName(){
        return name;
    }
    int getPrice(){
        return price;
    }

    int getStock(){
        return stock;
    }

    int restock(int qty){
        if(qty<=0){
            throw new IllegalArgumentException("Invalid restock");
        }
        this.stock = stock+qty;
        return stock;
    }

    int sell(int qty){
        if(qty<=0 || qty>stock){
            throw new IllegalArgumentException("Invalid selling qty");
        }
        int bill = qty*price;
        stock = stock-qty;
        return bill;
    }

    int changePrice(int newPrice){
        if(newPrice<=0){
            throw new IllegalArgumentException("Invalid price");
        }
        price = newPrice;
        return price;
    }

}

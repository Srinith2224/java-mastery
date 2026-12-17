package d5;

public class Shop {
    public static void main(String[] args){
        Product p1 = new Product("laptop",100,10);
        Product p2 = new Product("Pen",10);
        System.out.println("Product_name: "+p1.getName()); //laptop
        System.out.println("Product_price:"+p1.getPrice()); //100
        System.out.println("Stock:"+p1.getStock()); //10

        System.out.println("Product_name: "+p2.getName());


        System.out.println("ReStock:"+p1.restock(3));

        System.out.println("Bill:"+p1.sell(1));



        p1.changePrice(50);
        System.out.println(p1.getPrice()); //50

        p1.changePrice(-9);
        System.out.println(p1.getPrice());


    }
}

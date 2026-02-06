import java.util.*;
public class Main {
    public static void main(String[] args) {
        Store store = new Store("Globus","Bishkek");
        Poduct poducts = new Poduct("");


    }
}
class Store{
    private String storeName;
    private String Location;
    public Store(String storeName, String Location) {
        this.storeName = storeName;
        this.Location = Location;
    }

}

class Poduct extends Store {
    public  String poductName;
    public int price;
    public Poduct(String storeName, String Location, String poductName, int price) {
        super(storeName, Location);
        this.poductName = poductName;
        this.price = price;

    }
    public Poduct(String storeName, String Location) {
        super(storeName, Location);
        this.poductName = "";

    }
}

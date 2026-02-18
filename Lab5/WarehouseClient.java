package Lab5;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class WarehouseClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost");
            Warehouse warehouse = (Warehouse) registry.lookup("central_warehouse");

            String product = "Blackwell Toaster";
            double price = warehouse.getPrice(product);

            System.out.println("Product: " + product);
            System.out.println("Price: $" + price);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


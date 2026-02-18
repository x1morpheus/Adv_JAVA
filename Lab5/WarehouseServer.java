package Lab5;

import java.rmi.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class WarehouseServer {
    public static void main(String[] args) {
        try {
            System.out.println("Starting RMI Server...");
            WarehouseImpl warehouse = new WarehouseImpl();
            Warehouse stub = (Warehouse) UnicastRemoteObject.exportObject(warehouse, 0);

            // Start registry programmatically
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("central_warehouse", stub);

            System.out.println("Server is ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

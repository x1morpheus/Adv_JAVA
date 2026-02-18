package Lab5;

import java.rmi.*; 
public interface Warehouse extends Remote { 
double getPrice(String description) throws RemoteException; 
} 

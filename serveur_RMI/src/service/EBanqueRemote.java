package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Date;

public interface EBanqueRemote extends Remote {
    double conversion(double montant) throws RemoteException;
    Date GetServeurDate() throws RemoteException;
}
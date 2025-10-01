package karbecca.auca.service;

/**
 *
 * @author karbecca
 */


import karbecca.auca.model.Admin;
import karbecca.auca.model.RoleEnum;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface AdminService extends Remote {
    Admin insert(Admin admin) throws RemoteException;

    String update(Admin admin) throws RemoteException;

    String delete(int adminId) throws RemoteException;

     List<Object []> getAllAdmins() throws RemoteException;

    Admin getAdminById(int adminId) throws RemoteException;

    int getAdminCount() throws RemoteException;

    RoleEnum loginAdmin(String email, String password) throws RemoteException;
}

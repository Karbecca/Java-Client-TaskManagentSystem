package karbecca.auca.service;
/**
 *
 * @author karbecca
 */

import karbecca.auca.model.User;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public interface UserService extends Remote {
    User insert(User user) throws RemoteException;

    void update(User user) throws RemoteException;

    void delete(User user) throws RemoteException;

    List<User> getAllUsers() throws RemoteException;

    User getUserById(int userId) throws RemoteException;

    User getUserByEmail(String email) throws RemoteException;

    void user_display(DefaultTableModel model) throws RemoteException;

    int user_status(String[] change_rows, int rows) throws RemoteException;

    boolean authenticateUser(String email, String password) throws RemoteException;
}

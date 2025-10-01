package karbecca.auca.service;

import karbecca.auca.model.Task;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import java.util.UUID;

public interface TaskService extends Remote {
    Task insertTask(Task task) throws RemoteException;
    void updateTask(Task task) throws RemoteException;
    void deleteTask(UUID taskId) throws RemoteException;
    List<Object []> getAllTasks() throws RemoteException;
    Task getTaskById(UUID taskId) throws RemoteException;
}

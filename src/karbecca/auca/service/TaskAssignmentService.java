package karbecca.auca.service;

/**
 *
 * @author karbecca
 */

import karbecca.auca.model.TaskAssignment;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import java.util.UUID;

public interface TaskAssignmentService extends Remote {
    TaskAssignment insertTaskAssignment(TaskAssignment taskAssignment) throws RemoteException;

    void updateTaskAssignment(TaskAssignment taskAssignment) throws RemoteException;

    void deleteTaskAssignment(UUID assignmentId) throws RemoteException;

    List<Object []> getAllTaskAssignments() throws RemoteException;

    List<TaskAssignment> getAssignedTasksForUser(int userId) throws RemoteException;

    // Add other methods as needed
}

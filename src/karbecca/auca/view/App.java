/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package karbecca.auca.view;



import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import javax.swing.JOptionPane;

import karbecca.auca.model.Admin;
import karbecca.auca.service.AdminService;

public class App extends javax.swing.JFrame {

    public App() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        pack();
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(App.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

    // Initialize RMI connection
    try {
        Registry registry = LocateRegistry.getRegistry("127.0.0.1", 6000);
        AdminService adminService = (AdminService) registry.lookup("AdminService");

        java.awt.EventQueue.invokeLater(() -> {
            try {
                int adminCount = adminService.getAdminCount();
                
                if (adminCount <= 0) {
                    JOptionPane.showMessageDialog(null, "No Admin Registered");
                    int choice = JOptionPane.showConfirmDialog(
                        null, 
                        "Create a Super Admin Account First. Do you want to proceed?", 
                        "Confirmation", 
                        JOptionPane.YES_NO_OPTION
                    );

                    if (choice == JOptionPane.YES_OPTION) {
                        SuperAdminSignUpPage superAdminSignUp = new SuperAdminSignUpPage();
                        superAdminSignUp.setVisible(true);
                    } else {
                        System.exit(0);
                    }
                } else {
                    HomeForm home = new HomeForm();
                    home.setVisible(true);
                }
            } catch (RemoteException e) {
                JOptionPane.showMessageDialog(
                    null, 
                    "Failed to connect to server: " + e.getMessage(), 
                    "Connection Error", 
                    JOptionPane.ERROR_MESSAGE
                );
                System.exit(1);
            }
        });
        
    } catch (RemoteException | NotBoundException e) {
        JOptionPane.showMessageDialog(
            null, 
            "Failed to initialize RMI connection: " + e.getMessage(), 
            "Fatal Error", 
            JOptionPane.ERROR_MESSAGE
        );
        System.exit(1);
    }
    }

    // Variables declaration - do not modify                     
    // End of variables declaration                   
}


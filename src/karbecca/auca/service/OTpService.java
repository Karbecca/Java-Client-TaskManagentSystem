/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package karbecca.auca.service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import karbecca.auca.model.Otphandler;


/**
 *
 * @author karbecca
 */
public interface OTpService extends Remote{
    public String saveOTp(Otphandler otpObj) throws RemoteException;
    public boolean deleteOTP(Otphandler otpObj) throws RemoteException;
    public Boolean getOtpByEmail(Otphandler otpObj) throws RemoteException;
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package karbecca.auca.rw.utils;

import java.util.Random;

/**
 *
 * @author karbecca
 */
public class OtpGenerator {
    public static int get(){
        Random random = new Random();
        int num = 100000 + random.nextInt(9000000);
        return num;
    }
}

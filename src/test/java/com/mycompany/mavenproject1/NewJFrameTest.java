/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.mavenproject1;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author masr
 */
public class NewJFrameTest {
 
    
    @Test
    public void testLogin() {
       System.out.println("login");
       String username = "khaled55";
       String password = "8888";       NewJFrame instance = new NewJFrame();
       boolean expResult = true;
       boolean result = instance.login(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       //fail("The test case is a prototype.");
   }
    /**    * Test of signUp method, of class NewJFrame.     */    @Test
  public void testSignUp() {
       System.out.println("signUp");
       String id = "22000021";
        String fname = "alaa";
       String lname = "ali";
       String age = "21";
       String phone = "01080151904";
       String address = "assuit";
        String gender = "fmale";
      String username = "alaa55";
        String password = "8888";
        String confirmPassword = "8888";
       NewJFrame instance = new NewJFrame();
      boolean expResult = false;
        boolean result = instance.signUp(id, fname, lname, age, phone, address, gender, username, password, confirmPassword);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of updatePassword method, of class NewJFrame.
     */
    @Test
    public void testUpdatePassword() {
        System.out.println("updatePassword");
        String id = "2201562";
        String oldPass = "8855";
        String newPass = "88555";
        String confirmNewPass = "88555";
        NewJFrame instance = new NewJFrame();
        boolean expResult = false;
        boolean result = instance.updatePassword(id, oldPass, newPass, confirmNewPass);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of deleteStudent method, of class NewJFrame.
     */
    @Test
    public void testDeleteStudent() {
        System.out.println("deleteStudent");
        String id = "22000020";
        NewJFrame instance = new NewJFrame();
        boolean expResult = false;
        boolean result = instance.deleteStudent(id);
      assertEquals(expResult, result);
       // TODO review the generated test code and remove the default call to fail.
      //fail("The test case is a prototype.");
   }
    
}

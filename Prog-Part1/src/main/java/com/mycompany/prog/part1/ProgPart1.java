/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog.part1;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class ProgPart1 {

   public static void main(String[] args){
        
     Scanner input = new Scanner(System.in);
     
     String firstname, lastname, username, password, phone;
            
            System.out.print("Enter First Name: ");
            firstname = input.nextLine();
            System.out.print("Enter your Last Name: ");
            lastname = input.nextLine();
            System.out.print("Enter Username: ");
            username = input.nextLine();
            System.out.print("Enter Password: ");
            password = input.nextLine();
            System.out.print("Enter Phone number (strting with South African international code (+27)): ");
            phone = input.nextLine();
            
            Login login = new Login();
            
            boolean validatePhone = login. checkPhoneNumber(phone);
            boolean validateUsername = login.checkUserName(username);
            boolean validatePassword = login.checkPasswordComplexity(password);
            
            if(validateUsername == true){
            System.out.println("Username successfully captured. ");
    }else{
       System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
    }
            
    if (validatePassword == true){
            System.out.println("Password succeessfully captured, ");
    }else{
       System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
    } 
    
   if(validatePhone == true){
    System.out.println("Cell phone number successfully added. ");
    }else{
        System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
              
        
    if (validateUsername == true && validatePhone == true && true ){
        System.out.print("login now");
    }else {
        return;
    }
    
 
    }
   
   }
}

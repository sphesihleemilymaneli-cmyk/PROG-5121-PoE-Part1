
package com.mycompany.prog.part1;

/**
 *
 * @author Student
 */
public class Login{
    
    public Login() {
    
}

public boolean checkUserName(String username){
    if(username.contains("_") && username.length() <=5){
        return true;
    }else{
        return false;
    }
}
    public boolean checkPasswordComplexity(String password){
        
        String capital = (".*[A-Z].*");
        String small = (".*[a-z].*");
        String special = (".*[!@#$%^&*()].*");
        String digit = (".*\\d.*");
        
        if(password.length() >=8 && password.matches(capital) && password.matches(small) && password.matches(digit) &&password.matches(special)){
            return true;
        }
        else{
            return false;
        } 
    }

    public boolean checkPhoneNumber(String phone){
        
        String saCode = "+27";
        String firstThreeChars = phone.substring(0,3);
        
        int fourthDigit = Character.getNumericValue(phone.charAt(3));
        if(phone.length() <=12 && firstThreeChars.equals(saCode) && fourthDigit >=6 && fourthDigit <=8){
            return true;
        }
        else{
            return false;
        }
    }
    
    
    public boolean loginUser(String username, String password){
        boolean validUsername = checkUserName(username);
        boolean validPassword = checkPasswordComplexity(password);
        
        if(validUsername == true && validPassword == true){
            return true;
        }else{ 
            return false;
        }
    }
} 
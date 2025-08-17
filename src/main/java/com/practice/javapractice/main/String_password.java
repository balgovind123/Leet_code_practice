package com.practice.javapractice.main;
/*

A password is considered strong if the below conditions are all met:
It has at least 6 characters and at most 16 characters.
It contains at least one lowercase letter, at least one uppercase letter, and at least one digit.
It does not contain three repeating characters in a row (i.e., "Baaabb0" is weak, but "Baaba0" is strong).

Given a string password, return the minimum number of steps required to make password strong. if password is already strong, return 0.
In one step, you can:
Insert one character to password,
Delete one character from password, or
Replace one character of password with another character.

Example 1:
Input: password = "a"
Output: 5
Example 2:
Input: password = "aA1"
Output: 3
Example 3:
Input: password = "1337C0d3"
Output: 0

Constraints:
1 <= password.length <= 50
password consists of letters, digits, dot '.' or exclamation mark '!'.
 */
public class String_password {
    public static void main(String[] args) {
        String password="bbb12";
        int res = checkPassword(password);
        System.out.println(res);
    }

    private static int checkPassword(String password) {
        int len = password.length()-1;
        String regex = "[a-zA-Z0-9]";
        int count=0;
        if(password.matches(".*"+regex+".*")){
            if(len<6){
                count = 6-password.length();
                return count;
            }
        }
        int repeat=0;
        for(int i=0;i<len;i++){
            if(password.charAt(i)==password.charAt(i+1)){
                repeat++;
                if(repeat==3){
                    return 1;

                }
            }
        }
        return count;
    }
}

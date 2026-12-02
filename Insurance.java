/*Problem: Health Insurance Premium Calculator
An insurance company provides health insurance policies to customers based on their age and selected insurance plan. The insurance 
premium is calculated according to two age groups: 18 to 30 years and 31 to 60 years. For customers aged between 18 and 30, the premium 
is ₹500 for choice 1, ₹700 for choice 2, and ₹900 for any other choice. For customers aged between 31 and 60, the premium is ₹700 for 
choice 1, ₹900 for choice 2, and ₹1100 for any other choice. If the customer's age is below 18 or above 60, the system must display 
"Invalid age entered". Write a Java program to calculate and display the insurance premium based on the given age and choice.

Input Format
The first line contains an integer representing the customer's age. 
The second line contains an integer representing the selected insurance plan choice.

Output Format
Display the calculated insurance premium in the format Insurance:500, where 500 represents the applicable premium amount. 
If the entered age is outside the permitted range, display Invalid age entered. 

Testcases
Testcase 1:
Input: 25 1
Output: 500

Testcase 2:
Input: 34 2
Output: 900

Testcase 3:
Input: 66 3
Output: Invalid Age Entered

Testcase 4:
Input: 45 3
Output: 1100

Testcase 5:
Input: 21 2
Output: 700

Constraints:
0<=age<=100
0<choice<=3
*/

import java.util.*;
class Solution{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        int choice=sc.nextInt();
        if((age>=18) && (age<=30)){
            if(choice==1){
                System.out.print("500");
            }
            else if(choice==2){
                System.out.print("700");
            }
            else{
                System.out.print("900");
            }
        }
        else if((age>=31) && (age<=60)){
            if(choice==1){
                System.out.print("700");
            }
            else if(choice==2){
                System.out.print("900");
            }
            else{
                System.out.print("1100");
            }
        }
        else{
            System.out.print("Invalid Age Entered");
        }
    }
}
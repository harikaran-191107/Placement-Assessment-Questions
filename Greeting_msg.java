/*
Problem Statement
A software application displays a greeting message to users based on the current time.

The application receives two integer values representing the current hour and minute.

Your task is to write a program that determines which greeting message should be displayed based on the given time.

The application follows these rules:
If the time is before 12:00, display "Good morning!".
If the time is between 12:00 and 5:59, display "Good afternoon!".
If the time is above 6:00, display "Good evening!".
If the given time is invalid, display "Invalid Time".

Input Format
The first line contains an integer hour, representing the current hour.
The second line contains an integer minute, representing the current minute.

Output Format
Print one of the following messages based on the given time:
Good morning!
Good afternoon!
Good evening!
Invalid Time

Test cases
Testcase 1:
Input: 09 45
Output: Good morning!

Testcase 2:
Input: 12 06
Output: Good afternoon!

Testcase 3:
Input: 19 45
Output: Good evening!

Testcase 4:
Input: 23 06
Output: Good evening!

Testcase 5:
Input: 24 00
Output: Invalid time

Constraints
0<=hours<=23
0<=minutes<=59
 */

import java.util.*;
class Solution{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int hour=sc.nextInt();
        int minute=sc.nextInt();
        if((hour<12) && (minute>=0)){
            System.out.print("Good morning!");
        }
        else if(((hour>=12) && (hour<=17)) && ((minute>=1) && (minute<=59))){
            System.out.print("Good afternoon!");
        }
        else if(((hour>=18) && (hour<24)) && ((minute>=0) && (minute<=59))){
            System.out.print("Good evening!");
        }
        else{
            System.out.print("Invalid Time");
        }
    }
}
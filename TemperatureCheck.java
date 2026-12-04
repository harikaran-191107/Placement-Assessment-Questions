/*Problem Statement
Given an integer as an input, representing the temperature in centigrade. Determine the weather conditions based on the temperature.
Temperature < 0, then print "Freezing weather".
Temperature 0 - 9, then print "Very cold weather".
Temperature 10 - 19, then print "Cold weather".
Temperature 20 - 29, then print "Normal in temperature".
Temperature 30 - 39, then print "It's hot".
Temperature >= 40, then print "It's very hot".

Constraints:
−100 ≤ T ≤ 100


Input:
The input consists of a single integer T, representing the temperature.

Output:
The output prints the weather conditions based on the given temperature.

Refer to the sample outputs for the formatting specifications.﻿


Sample Test Cases
Testcase:1
Input:-2
Output:Freezing weather

Testcase:2
Input:0
Output:Very cold weather

Testcase:3
Input:10
Output:Cold weather

Testcase:4
Input:20
Output:Normal in temperature

Testcase:5
Input:30
Output:It's hot

Testcase:6
Input:44
Output:It's very hot*/

import java.util.*;
class Solution{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        if(t>=40){
            System.out.print("It's very hot");
        }
        else if(t>=30 && t<=39){
            System.out.print("It's hot");
        }
        else if(t>=20 && t<=29){
            System.out.print("Normal in temperature");
        }
        else if(t>=10 && t<=19){
            System.out.print("Cold weather");
        }
        else if(t>=0 && t<=9){
            System.out.print("Very cold weather");
        }
        else{
            System.out.print("Freezing weather");
        }
    }
}

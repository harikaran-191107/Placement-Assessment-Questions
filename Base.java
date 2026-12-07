/*
Problem Statement

A team of computer scientists is building a new number system for a fictional planet where all mathematical calculations are done using 
base-5 instead of base-10. To help them with their research, you are tasked with creating a tool that converts Earth’s decimal numbers 
into their base-5 equivalents. This tool will allow them to analyze Earth data in their native number system.
Write a program that takes a single decimal number as input and prints its base-5 representation.

Constraints 
0 ≤ N ≤ 106

Input
The input contains an integer N representing the decimal number to be converted to base-5.

Output
The output prints "Base-5: B" Where B(int) is the base-5 equivalent of the input decimal number.

Sample Test Cases
Testcase 1:
Input
5

Output
Base-5: 10

Testcase 2:
Input
0
Output
Base-5: 0 */

import java.util.Scanner;
class Solution{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = 0;
        int place = 1;
        if (n == 0) {
            result = 0;
        }
        while (n > 0) {
            int rem = n % 5;
            result = result + rem * place;
            place = place * 10;
            n = n / 5;
        }
        System.out.println("Base-5: " + result);
    }
}

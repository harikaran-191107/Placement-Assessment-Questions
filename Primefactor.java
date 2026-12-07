/*
Problem Statement

Rekha wants to create a program to count the occurrences of a specific prime number in the list of all prime factors for every number within
a given range.For example, given the limits 2 and 8, the numbers in this range are 2, 3, 4, 5, 6, 7, 8. The prime factors of these numbers are
2; 3; 2, 2; 5; 2, 3; 7; 2, 2, 2. If the particular prime number is 3, then the count of occurrences is 2.
As Rekha's friend, your task is to guide her.

Constraints 
1 ≤ l, r ≤ 200
1 ≤ p ≤ 200

Input
The input consists of three integers: l (lower limit), r (upper limit), and p (the prime number to count).

Output
The output prints the number of occurrences of the prime number p in the list of all prime factors for numbers from l to r.
If p is not a prime number, print "[p] is not a prime number."

Sample Test Cases
Testcase 1:
Input
2
8
3

Output
2

Testcase 2:
Input
22
45
5

Output
6

Testcase 3:
Input
23
48
6

Output
6 is not a prime number. 
*/

import java.util.Scanner;
public class Solution {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int r = sc.nextInt();
        int p = sc.nextInt();
        boolean prime = true;
        if(p<=1){
            prime = false;
        } 
        else{
            for(int i=2;i<= Math.sqrt(p);i++) {
                if (p%i==0) {
                    prime=false;
                    break;
                }
            }
        }
        if(!prime){
            System.out.println(p + " is not a prime number.");
        } 
        else{
            int count=0;
            for(int i=l;i<=r;i++){
                int num=i;
                while(num%p==0){
                    count++;
                    num=num/p;
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}

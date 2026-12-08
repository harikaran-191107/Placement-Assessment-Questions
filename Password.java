/* 
Problem Statement
A digital security firm is designing unique access codes for its authentication system. A valid access code is a non-negative integer
where no digit repeats itself. Given a security clearance level n, the system must count all valid unique-digit access codes x in 
the range 0 ≤ x < 10ⁿ.Your task is to return the total count of valid unique-digit access codes that can be issued for the given
clearance level.

Constraints
0 ≤ n ≤ 8

Input
The first line contains a non-negative integer n, representing the security clearance level of the authentication system.

Output
The output prints a single integer, the total count of valid unique-digit access codes in the range 0 ≤ x < 10ⁿ.

Sample Test Cases
Testcase 1:
Input
8

Output
2345851

Testcase 2:
Input
7

Output
712891
*/
import java.util.Scanner;
class Solution{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=1;
        int num=9;
        for(int i=1;i<=n;i++){
            count=count+num;
            num=num*(10-i);
        }
        System.out.println(count);
    }
}

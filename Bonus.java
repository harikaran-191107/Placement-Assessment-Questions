/*Problem Statement
Ravi is designing a performance-based bonus system for employees. The bonus is determined based on the following rules:
If PerformanceRating ≥ 8, YearsOfExperience ≥ 5, and LeaveDays ≤ 10, the employee is in the Excellent category and receives 30% of BaseSalary as bonus.
If PerformanceRating ≥ 6, YearsOfExperience ≥ 3, and LeaveDays ≤ 15, the employee is in the Good category and receives 20% of BaseSalary as bonus.
If PerformanceRating ≥ 4 and LeaveDays ≤ 20, the employee is in the Average category and receives 10% of BaseSalary as bonus.
If none of the above conditions are met, the employee is in the No Bonus category and receives 0 bonus.

Write a program to read an employee’s performance rating, years of experience, leave days, and base salary, and then print the bonus category and bonus amount based on the rules above.

Constraints 
1 ≤ PerformanceRating ≤ 10
0 ≤ YearsOfExperience ≤ 40
0 ≤ LeaveDays ≤ 30
10,000 ≤ BaseSalary ≤ 1,000,000

Input
The first line contains an integer PerformanceRating (1–10).
The second line contains an integer YearsOfExperience.
The third line contains an integer LeaveDays taken by the employee.
The fourth line contains an integer BaseSalary in rupees.

Output
The first line prints "Bonus_Category X", where X is Excellent, Good, Average, or No Bonus.
The second line prints "Bonus_Amount Y", where Y is the calculated bonus amount in rupees.

Sample Test Cases
Testcase:1
Input:
9
6
8
50000

Output:
Bonus_Category Excellent
Bonus_Amount 15000

Testcase:2
Input:
7
4
12
50000

Output:
Bonus_Category Good
Bonus_Amount 10000*/

import java.util.*;
class Solution{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int perf=sc.nextInt();
        int year=sc.nextInt();
        int leave=sc.nextInt();
        int bs=sc.nextInt();
        int bonus;
        int total;
        if(year>=5 && perf>=8 && leave<=10){
            bonus=bs*3/10;
            total=bs+bonus;
            System.out.println("Bonus_Category Excellent");
            System.out.print("Bonus_Amount"+bonus);
        }
        else if(year>=3 && perf>=6 && leave<=15){
            bonus=bs*2/10;
            total=bs+bonus;
            System.out.println("Bonus_Category Good");
            System.out.print("Bonus_Amount"+bonus);
        }
        else if(leave<=20 && perf>=4){
            bonus=bs*1/10;
            total=bs+bonus;
            System.out.println("Bonus_Category Average");
            System.out.print("Bonus_Amount"+bonus);
        }
        else{
            bonus=0;
            total=bs+bonus;
            System.out.println("Bonus_Category No bonus");
            System.out.print("Bonus_Amount"+bonus);
        }
    }
}

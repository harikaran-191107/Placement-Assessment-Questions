/*
Problem Statement
Ramesh is developing a fitness tracking application that analyzes a person’s daily step count over multiple days. Using looping statements, he needs to calculate the total steps, average steps per day, count the number of days the target was achieved, and identify the highest step count. Help him to implement the task.

Constraints 
n should be between 1 and 30
daily_steps should be between 0 and 50000
Daily target is fixed as 10000 steps

Input:
The first line of input consists of Integer n
The second line of input consists of Integer daily_steps for n days

Output:
The first line of output prints: TotalSteps total_steps
The second line of output prints: AverageSteps average_steps
The third line of output prints: TargetAchievedDays target_days
The fourth line of output prints: HighestSteps highest_steps

Sample Test Cases
Testcase1 :
Input:
5
8000 9000 10000 11000 7000

Output:
TotalSteps 45000
AverageSteps 9000.00
TargetAchievedDays 2
HighestSteps 11000

Testcase 2:
Input:

7
10000 9800 10500 11000 9500 12000 13000

Output:
TotalSteps 75800
AverageSteps 10828.57
TargetAchievedDays 5
HighestSteps 13000*/

import java.util.*;
class Solution{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        double avg=0;
        int target=0;
        int count=0;
        int max=0;
        if(n>=1 && n<=30){
            for(int i=1;i<=n;i++){
                int ds=sc.nextInt();
                if(ds>=0 && ds<=50000){
                    sum=sum+ds;
                    avg=sum/n;
                }
                if(ds>max){
                    max=ds;
                }
                if(ds>=10000){
                    count++;
                }
                //target=count;
            }
            System.out.println("Totalsteps:"+sum);
            System.out.printf("AverageSteps:%.2f\n",avg);
            System.out.println("TargetArchivedDays:"+count);
            System.out.print("HighestSteps:"+max);
        }
        

            
        
        





    }
}

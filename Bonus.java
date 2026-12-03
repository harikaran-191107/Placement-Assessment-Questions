import java.util.*;
class Solution{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int bs=sc.nextInt();
        int year=sc.nextInt();
        int perf=sc.nextInt();
        int bonus;
        int total;
        if(year>=5 && perf>=8){
            bonus=bs*4/10;
            total=bs+bonus;
            System.out.println("Employee status: Excellence");
            System.out.print("Bonus:"+bonus);
        }
        else if(year>=4 && perf>=6){
            bonus=bs*3/10;
            total=bs+bonus;
            System.out.println("Employee status: Very good");
            System.out.print("Bonus:"+bonus);
        }
        else if(year>=3 && perf>=6){
            bonus=bs*2/10;
            total=bs+bonus;
            System.out.println("Employee status: Good");
            System.out.print("Bonus:"+bonus);
        }
        else{
            bonus=0;
            total=bs+bonus;
            System.out.println("Employee status: Poor");
            System.out.print("Bonus:"+bonus);
        }
    }
}
import java.util.*;
class Solution{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        if(t>30){
            System.out.print("Very hot weather");
        }
        else if(t<=30 && t>20){
            System.out.print("Hot weather");
        }
        else if(t<=20 && t>10){
            System.out.print("Humid weather");
        }
        else if(t<=10 && t>0){
            System.out.print("Cold weather");
        }
        else{
            System.out.print("Very cold weather");
        }
    }
}
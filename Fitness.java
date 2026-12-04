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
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
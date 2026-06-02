package Module3;

import java.util.Scanner;

public class Question4 {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the year");
        int n=sc.nextInt();
        if((n%4==0 && n%100 !=0) || (n%400==0)){
            System.out.println("Its a leap year");
        }else{
            System.out.println("Not a leap year");
        }
    }
}

package Module3;
import java.util.*;

public class Question2 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int a=sc.nextInt();
        System.out.println("Enter the second number");
        int b=sc.nextInt();
        System.out.println("Enter the operator(e.g +,-,*,/)");
        String operator=sc.next();
        if(operator.charAt(0)=='+'){
            System.out.println(a+b);
        }
        else if(operator.charAt(0)=='-'){
            System.out.println(a-b);
        }
        else if(operator.charAt(0)=='*'){
            System.out.println(a*b);
        }else{
            if(b==0){
                System.out.println("invalid");
            }else{
            System.out.println(a/b);}
        }
    }
}


import java.util.Random;
import java.util.Scanner;

public class OtpGenerator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        sc.close();
        Random gen=new Random();
        /*int min=100000;
        int max=999999;
        System.out.println(min+gen.nextInt(max-min+1));*/
        int digits=5;
        int min=(int)Math.pow(10,digits-1);
        int max=(int)Math.pow(10,digits);
        int otp=min+gen.nextInt(max-min);
        System.out.println(otp);
    }
}

import java.util.Random;

class OTP5{
    public static void main(String[] args) {
        /*System.out.println("java ver:"+System.getProperty("java.version"));
        System.out.println("jvm name:"+System.getProperty("java.vm.name"));
        System.out.println("cpu cores:"+Runtime.getRuntime().availableProcessors());
        int otp=(int)(Math.random()*90000)+10000;
        System.out.println(otp);*/

        int dig=5;
        Random random=new Random();
        int min=(int)Math.pow(10,dig-1);
        int max=(int)Math.pow(10,dig);
        int otp=min+random.nextInt(max-min);
        System.out.println(otp);

        String[] names={"Yashasvi","Kowshik","challagundla"};
        int idx=random.nextInt(names.length);
        String name=names[idx];
        System.out.println(name);

    }
}
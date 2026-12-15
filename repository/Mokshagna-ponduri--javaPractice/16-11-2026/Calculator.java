public class Calculator {
    /*static int add(int a,int b){
        return a+b;
    }
    static int sub(int a,int b){
        return a-b;
    }
    static int mul(int a,int b){
        return a*b;
    }*/
   @FunctionalInterface 
   interface Cal{
    int calculate(int a,int b);
   }
    public static void main(String[] args) {
        //System.out.println(add(10,20));
        Cal add=(a,b)->a+b;
        Cal mul=(a,b) -> a*b;
        System.out.println(add.calculate(10,20));
        System.out.println(mul.calculate(10,20));
    }
}

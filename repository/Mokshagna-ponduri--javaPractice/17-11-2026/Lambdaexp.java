@FunctionalInterface 
interface Operation{
    void execute();
}
@FunctionalInterface 
interface Square{
    int calculate(int a);
}
@FunctionalInterface 
interface Addition{
    int add(int a, int b);
}
public class Lambdaexp {
    public static void main(String[] args){
        //No parameter
        Operation welcome=() ->System.out.println("Print the data....");
        //one parameter
        Square square=n->n*n;
        //two parameters
        Addition addition=(a,b)->a+b;
        //multiple statements
        Addition  mul =(a,b)->{
            int result=a*b;
            System.out.println(result);
            return result;
    };

        welcome.execute();

        System.out.println(square.calculate(3));
        System.out.println(addition.add(10, 20));
        System.out.println(mul.add(5, 4));

    }
}

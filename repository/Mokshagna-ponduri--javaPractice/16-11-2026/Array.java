import java.util.List;
import java.util.Arrays;
import java.util.function.Consumer;
public class Array{
    public static void main(String[] args){
        List<Integer> salaries = Arrays.asList(25000,50000,90000);
        /*for(Integer salary : salaries){
            if(salary>40000){
                System.out.println(salary);
            }
        }*/
        salaries.forEach(new Consumer<Integer >(){
            @Override
            public void accept(Integer salary){
                if(salary>40000){
                    System.out.println(salary);
                }
            }
        });
    }
}
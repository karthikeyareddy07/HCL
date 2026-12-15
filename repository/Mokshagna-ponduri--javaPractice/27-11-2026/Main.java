import java.util.concurrent.CompletableFuture;
public class Main{
    public static void main(String[] args){
        CompletableFuture<String> result=CompletableFuture.supplyAsync(()->{
            return "ORDERID202";
        }).thenCompose(id->{
            return CompletableFuture.supplyAsync(()->{
                return "order id is: " +id;
            });
        });
    System.out.println(result.join());
    }
}

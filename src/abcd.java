import java.util.concurrent.Callable;

public class abcd implements Callable<Object> {

    @Override
    public Object call() {
        for(int i=0;i<10;i++){
            System.out.println(i + " " + Thread.currentThread().getName());
        }
        return "abc";
    }
}

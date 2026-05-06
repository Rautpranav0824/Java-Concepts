package fibonacci;

// this is for multiple recurssion calls :- in 1 func you can recursively call multiple time
public class fibonacci {

    public static int fibo (int n){
        if(n<=1){
            return n;
        }

        return fibo(n-1)+fibo(n-2);
    }
    public static void main(String[] args) {
        System.out.println(fibo(4));
    }
}

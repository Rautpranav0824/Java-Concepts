package Factorial;

public class factorial {
    public static int factFunc (int i ){
        if (i == 0){
            return 1;
        }
        return i * factFunc(i-1);
    }

    public static int factPar(int i , int sum){
        if ( i < 1){
            return sum;
        }
        return factPar(i-1 , sum * i );
    }

    public static void main(String[] args) {
        System.out.println(factFunc(5));
        System.out.println(factPar(5,1));
    }
}

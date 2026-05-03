package functional;

public class function {
    public static int summation(int i){
        if ( i == 0){
            return 0;
        }
        return i + summation(i-1);
    }
    public static void main(String[] args) {
        System.out.println( summation(3));
    }
}

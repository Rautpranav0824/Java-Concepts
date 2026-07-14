package Parametrised;

public class parametric {
    public static void summation(int i  , int sum){
        if(i < 1){
            System.out.println(sum);
            return;
        }
        summation(i-1,sum+i);

    }
    public static void main(String[] args) {
        summation(3,0);
    }
}

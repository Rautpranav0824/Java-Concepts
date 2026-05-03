package problem4;

public class backtrack {
    public static void back(int i , int n){
        if(i>n){
            return;
        }
        back(i+1,n);
        System.out.println(i);
    }
    public static void main(String[] args) {
        back(1,3);
    }
}

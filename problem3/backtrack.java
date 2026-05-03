package problem3;

public class backtrack {
    public static void back(int start , int end){
        if(start < 1){
            return;
        }
        back(start-1,end);
        System.out.println(start);
    }
    public static void main(String[] args) {
        back(3,3);
    }
}

public class Main {
    public static void name(int count , int end){
        if(count>end){
            return ;
        }
        System.out.println(" Pranav ");

        name(count+1,end);
    }

    public static void oppCount(int start , int end){
        if(end < start){
            return;
        }
        System.out.println(end);
        oppCount(start,end-1);
    }

    public static void main(String[] args) {
        name(1,5);
        oppCount(1,4);
    }
}
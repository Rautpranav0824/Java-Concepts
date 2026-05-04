package StringPalindrome;

public class palindrome {
    public static boolean check (String a , int i){
        if ( i >= a.length()/2){
            return true;
        }
        if(a.charAt(i) != a.charAt(a.length()-i-1)){
            return false;
        }
        return check(a,i+1);

    }

    public static void main(String[] args) {
        System.out.println(check("MADAM",0));
    }
}

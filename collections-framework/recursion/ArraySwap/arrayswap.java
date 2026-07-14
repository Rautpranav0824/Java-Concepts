package ArraySwap;

public class arrayswap {

    public static void swap( int [] arr ,int a , int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b]= temp ;
    }

    public static int[] arrswap(int [] arr , int l , int r){ // this method uses 2 pointer --> l and r
        if ( l >= r){
            return arr;
        }
        swap(arr , l , r);
        arrswap(arr,l+1,r-1);
        return arr;
    }

    public static int[] swaparr(int [] arr , int i){   // this method uses 1 pointer --> i
        if( i >= arr.length/2){
            return arr;
        }
        swap(arr, i , arr.length-i-1);
        swaparr(arr,i+1);
        return arr;
    }

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        int [] arr1 = {6,7,8,9,10};

        arrswap(arr,0,arr.length-1);

        System.out.println(java.util.Arrays.toString(arr));

        swaparr(arr1,0);

        System.out.println(java.util.Arrays.toString(arr1));


    }
}

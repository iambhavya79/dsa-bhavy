package striversheet.arrays.easy;

public class missing_elements {
    public static void main(String[] args) {
        int arr[] = {1,3,4,5,6};
        System.out.println(missing(arr));
    }
    static int missing(int arr[]){
        int n = arr.length+1;
        int asum = 0;
        for(int i = 0 ; i<arr.length;i++){
            asum = asum + arr[i];
        }
        int tsum = (n*(n+1))/2;
        int ms = tsum - asum;
        return ms;
    }
}

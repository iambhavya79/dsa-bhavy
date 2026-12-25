package striversheet.arrays.easy;

public class pratice {
    static void missingele(int arr[]){
        int asum = 0;
        int n = arr.length ;
        for(int i = 0 ; i<arr.length;i++){
            asum = asum + arr[i];
        }
        int tsum = (n*(n+1))/2;
        int miss = tsum - asum;
       System.out.println(miss);
}
public static void main(String[] args) {
    int arr[] = {3,0,1};
    missingele(arr);
}
}

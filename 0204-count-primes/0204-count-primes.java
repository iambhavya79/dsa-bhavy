class Solution {
    public int countPrimes(int n) {
        boolean[] isCom = new boolean[n];
        if(n<=1){
            return 0;
        }
        for(int i = 2 ; i<=Math.sqrt(n);i++){
            if(isCom[i]){
                continue;
            }
            for(int j = i * i ; j<n;j=j+i){
                isCom[j] = true;
            }
        }
        int count = 0 ; 
        for(int i = 2; i<n ; i++){
            if(!isCom[i]){ 
             count +=1;
            }
        }
        return count;
    }
}
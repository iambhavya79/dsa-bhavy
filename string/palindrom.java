package string;

public class palindrom {
    public static void main(String[] args) {
     System.out.println(pali("racecar"));
     
    }
    static boolean pali(String str){
        int left = 0 ; 
        int right = str.length() - 1 ; 
        while(left<right){
            if(str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }  
   }



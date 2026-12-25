package dsa;

public class hl {
  public static void main(String[] args) {
    int n = 10;
    for(int i = 1; i<=n;i++){
        for(int j = 1; j<=n-1;j++){
            System.out.println(" ");
        }
        for(int j = 1; j<= 2 ;j++){
            if(j == 1 || i == 1 ){
                System.out.println("*");
            }
            else{System.out.println(" ");}
        }
    }
    System.out.println();
}

package recursion;

public class fibonaci {
  public static void fib(int n){
    int p2=0;
    int p1=1;
int curr=0;
    for(int i=2;i<=n;i++){
         curr=p2+p1;
        System.err.println(curr + "");
        p2=p1;
        p1=curr;
    }
   }

    public  static void main(String[] args){
            fib(5);
        }
}

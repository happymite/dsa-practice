package recursion;

public class apowb {
    public static int pow(int a ,int b){
        if (b==0){
            return 1;
        }
        int smallpow = pow(a,b/2);
      if(b%2==0){
        return smallpow * smallpow;
        }
        return a*smallpow*smallpow;
    }
    public static void main(String [] args){
        System.err.println(pow(8,9));
    }
    
}

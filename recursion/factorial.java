package recursion;

public class factorial {
    public static void main(String[] args){
        System.err.println(fact(5));
    }

    static int fact(int n){
        if(n==0){
            return 1;
        }

        return n*fact(n-1);


    }
}

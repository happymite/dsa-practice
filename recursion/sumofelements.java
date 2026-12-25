package recursion;

public class sumofelements {
    public static int sumofarr(int[]arr, int idx){
        if(idx==arr.length){
            return 0;
        }
          int smallans = sumofarr(arr, idx+1);
    return smallans + arr[idx];
    }
  
    
    public static void main(String [] args){
        int [] arr={9,2,3,4,5};
        int totalsum = sumofarr(arr,0);
        System.err.println(totalsum);
    }
}

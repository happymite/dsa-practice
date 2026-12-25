package backtracking;
import java.util.*;

public class maze1 {
public static void main(String[] args) {
        System.out.println(pathret("",3,3));
    }


     static ArrayList<String>pathret(String p,int r ,int c) {
        if(r==1 && c==1){
            ArrayList<String>list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String>list = new ArrayList<>();

        if(r>1){
            list.addAll(pathret(p+"D",r-1,c));
        }

        if(c>1){
            list.addAll(pathret(p+"R",r,c-1));
        }

        return list;

}

}

    
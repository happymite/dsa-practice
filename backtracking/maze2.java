package backtracking;

import java.util.ArrayList;

public class maze2 {
    public static void main(String[] args) {
        System.out.println(pathretdiag("",3,3));
    }


     static ArrayList<String>pathretdiag(String p,int r ,int c) {
        if(r==1 && c==1){
            ArrayList<String>list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String>list = new ArrayList<>();

        if(r>1){
            list.addAll(pathretdiag(p+"v",r-1,c));
        }

        if(c>1){
            list.addAll(pathretdiag(p+"h",r,c-1));
        }

        if(r>1 && c>1){
            list.addAll(pathretdiag(p+"D",r-1,c-1));
        }

        return list;

}

}

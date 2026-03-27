// import java.util.*;
// import java.lang.*;

public class Q2 {

    static int bittu(int num){
        int res;
        String bin="";
        while (num!=0) {
            bin=(num&1)+bin;
            num=num>>1;
        }

        bin=bin.replace("1","2");
        bin=bin.replace("0", "1");
        bin=bin.replace("2", "0");

        res=Integer.parseInt(bin,2);

        return res;
    }
    
    public static void main(String[] args) {
        int n=10;
        System.out.println(bittu(n));
    }
}

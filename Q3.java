public class Q3 {
    static int sunday(String day,int num){

        String [] bar={"sun","mon","tue","wed","thu","fri","sat"};
        int idx=0;
        for(int i=0;i<7;i++){
            if (bar[i]==day) {
                idx=i;
            }
        }

        int count=(num)/7;
        int odd=num%7;
        if (idx==0 && odd>0) 
            count++;
        else if(idx+odd>=7)
            count++;

        return count;
    }

    public static void main(String[] args) {
        int num=20;
        String day="mon";

        System.out.println(sunday(day, num));
    }
}

public class Q7 {
    public static void main(String[] args) {
        String fur="abbbaabbb";
        int L=5;

        int len=fur.length();

        int count=0;
        int sub=0;
        int max=0;
        int res=0;

        for(int i=0;i<len;i++){
            if (fur.charAt(i)=='a') {
                count++;
            }
            if (i%L==0) {
                sub++;
                count=0;
            }
            if (max<count) {
                res=sub;
            }
        }

        System.out.println(res);
       
       

    }
}

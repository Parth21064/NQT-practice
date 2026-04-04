public class Q11 {
    public static void main(String[] args) {
        String para="Bidhan is a good boy,He always go to collge on time,He like to spread love in the world,but nobody actuly give him the love and care he deserves";
        int paralen=para.length();
        int len=0;
        int max=0;

        for(int i=0;i<paralen;i++){
            len++;
            if (para.charAt(i)==',') {
                len=0;
            }
            
            if (max<len) {
                max=len;
            }

        }

        System.out.println(max);
    }
}

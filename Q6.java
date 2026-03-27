public class Q6 {
    public static void main(String[] args) {
        int price=1;
        int num=5432;
        while (num>0) {

            int rem=num%10;
            price*=rem;
            num/=10;

        }

        System.out.println(price);
    }
}

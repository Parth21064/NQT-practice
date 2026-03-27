public class Q8 {

    static int fact(int n){
        if (n==0||n==1) {
            return 1;
        }
        else
            return n*fact(n-1);
    }
//The explanation was wrong in the question need to check
    public static void main(String[] args) {
        int member=10;

        System.out.println(fact(member-1)*2);



    }
}

import java.util.Scanner;

public class Q9 {

    static int sumD(int num){
        if (num==0) {
            return 0;
        }
        else 
            return (num%10) + sumD(num/10);
    }

    static int demo(int num,int N){

        if (num==0) {
            return 0;
        }

        while (true) {
        int res=0; 
        
        for(int i=0;i<N;i++){
            res+=sumD(num);
            if (res<10) {
                
                return res;
            }

        }
        num=res;
    }

    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int num=sc.nextInt();
        int N=sc.nextInt();

        System.out.println(demo(num, N));
        
    }
}

public class Q10 {

    static int fines(int []arr,int date,int fine){
        int count=0;
        for(int i=0;i<arr.length;i++){
            
            if (date%2!=arr[i]%2) {
                count++;
            }
        }

        return count*fine;
    }

    public static void main(String[] args) {
        int []arr={5,4,3,7};
        int date=12;
        int fine=200;

        System.out.println(fines(arr, date, fine));
    }
}

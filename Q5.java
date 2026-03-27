public class Q5 {
    static int counts(int []arr){
        int count=0;
        int len=arr.length;
        int max=Integer.MIN_VALUE;
        for(int i =0;i<len;i++){
            if (arr[i]>max) {
                max=arr[i];
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int []arr1={7,4,8,2,9};
        int []arr2={3,4,5,8,9};

        System.out.println(counts(arr1));
        System.out.println(counts(arr2));
    }
}

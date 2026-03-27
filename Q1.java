public class Q1 {

    static int []choclate(int arr[],int N){
        int [] res=new int[N];

        int idx=0;

        for(int i=0;i<N;i++){
            if (arr[i]!=0) {
                res[idx]=arr[i];
                idx++;
            }
        }

        return res;
    }

    static void printArr(int []arr){
        System.out.print("[");
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int len=6;
        int arr[]={1,0,4,0,5,0};

        printArr(choclate(arr, len));


    }
}

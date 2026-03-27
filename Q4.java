public class Q4 {

    static void sort(int []arr){
        int c0,c1,c2;

        c0=0;
        c1=0;
        c2=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i]==0) {
                c0++;
            }
            else if(arr[i]==1)
                c1++;
            else
                c2++;
        }

        int []res=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            
            if(i<c0)
                res[i]=0;
            else if(i>=c0 && i<c0+c1)
                res[i]=1;
            else
                res[i]=2;
        }

        for(int i=0;i<res.length;i++){
        System.out.println(res[i]+" , ");
        }

        
    }
    public static void main(String[] args) {
        int []arr={2,1,0,2,1,0,0,1,2,0};

        sort(arr);

    }
}

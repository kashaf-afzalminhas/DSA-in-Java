package arrays;

class SubarraySum{
    static void subarray(int[] arr){
        int[] prefix=new int[arr.length];
        int sum=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            sum=arr[i]+sum;
            prefix[i]=sum;
        }
        int[] subarray=new int[(n*(n+1))/2];
        int k=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                subarray[k]=prefix[i]+arr[j];
            }
        }
    }
    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,4,5};
        subarray(arr);
    }
}
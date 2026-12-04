public class Covid {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,13};
        int n = 2;
        int N = arr.length;
        for(int i =0 ;i<N;i++){
            System.out.print(Integer.toBinaryString(arr[i] >> n)+" ");
        }
    }
}

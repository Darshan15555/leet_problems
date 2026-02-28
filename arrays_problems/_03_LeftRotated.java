public class _03_LeftRotated {

    public static void reverse(int[] arr,int start,int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    public static void rotate(int[] nums, int k) {

        int n=nums.length-1;
           k=k%(n+1);
       int step=1;
       
        reverse(nums,0,k-1);
        reverse(nums,k,n);
        reverse(nums,0,n);


       

        
    }
    public static void main(String args[]) {
        int arr[] = {10, 20, 30, 40, 50};

        System.out.println("Before rotation:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        int k=3;

        rotate(arr,k);

        System.out.println("\nAfter left rotation " + k + " step:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    
}

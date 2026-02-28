public class _02_RightRotated {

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
       
        reverse(nums,0,n);
        reverse(nums,0,k-1);
        reverse(nums,k,n);


       

        
    }
    public static void main(String args[]) {
        int arr[] = {10, 20, 30, 40, 50};

        System.out.println("Before rotation:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        rotate(arr, 3);

        System.out.println("\nAfter  right rotation:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    
}

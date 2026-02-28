public class test {
 public static  int maxSubArray(int[] nums) {
        int n=nums.length;
        int max=nums[0];
        int previous=-100;
        
        for(int i=0;i<n;i++){
            int sum=0;
            for(int l=i;l<n;l++){
                sum+=nums[l];
                if(sum>max){
                     max=sum;
                    
                }
                if(previous<max) previous=max;
               

            }
            
            

        }
        return previous;
        
    }
    public static void main(String[] args) {
        int arr[] = {-7, -8, -16, -4, -8, -5, -7, -11, -10, -12, -4, -6, -4, -16, -10 };
        int l = maxSubArray(arr);  // Now the method exists
        System.out.println(l);
    }
}
class _01_Single_Sorted {
    public static int singleNonDuplicate(int[] nums) {
        
        int low=1;
        int high=nums.length-1;
         int n=nums.length;
        if(n==1){
            return nums[0];
        }
        if(nums[0]!=nums[1]){
            return nums[0];
        }
        else if(nums[n-1]!=nums[n-2]){
            return nums[n-1];
        }
        while(low<=high){
            int mid=(low+high)/2;
            
                    if(nums[mid]!=nums[mid-1] && nums[mid]!= nums[mid+1]){
                        return nums[mid];
                    }
                    else if(nums[mid]==nums[mid-1] && mid % 2 !=0 || nums[mid]==nums[mid+1] && mid % 2 ==0){
                        low=mid+1;
                    }
                    else{
                        high=mid-1;
                    }
            
            
        }
        return -1;

    }
    public static void main(String args[]){

        int arr[]={1,1,2,2,3,3,4,4,5,5,6,7,7,8,8};
        int ans = singleNonDuplicate(arr);
        System.out.println(ans);
    }
}
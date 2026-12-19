class Solution {
    public int search(int[] nums, int target) {
        return binarysearch(0,nums.length-1,nums,target);
    }
    private int binarysearch(int l, int r, int[] nums, int target){
        if (l > r){
            return -1;
        }
        int mid = l+(r-l)/2;
        
        if(nums[mid] == target){
            return mid;
        }
        else if (nums[mid] > target){
            return binarysearch(l,mid-1,nums,target);
        }
        else{
            return binarysearch(mid+1,r,nums,target);
        }
    }
}

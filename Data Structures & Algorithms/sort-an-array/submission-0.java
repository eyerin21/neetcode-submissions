class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;
        mergeSort(nums,0,n-1);
        return nums;
    }

    public void mergeSort(int[] nums, int left, int right){
        if(left < right){
            int mid = (left+right)/2;

            mergeSort(nums,left,mid);
            mergeSort(nums,mid+1,right);
            merge(nums,left,mid,right);
        }
    }

    public void merge(int[] nums, int left, int mid, int right){
        int i = left, j = mid+1;
        List<Integer> tmp = new ArrayList<>();

        while(i <= mid && j <= right){
            if(nums[i] <= nums[j]){
                tmp.add(nums[i]);
                i++;
            }
            else{
                tmp.add(nums[j]);
                j++;
            }
        }

        while(i <= mid){
            tmp.add(nums[i++]);
        }

        while(j <= right){
            tmp.add(nums[j++]);
        }

        for(int idx=left; idx <= right; idx++){
            nums[idx] = tmp.get(idx-left);
        }
    }
}

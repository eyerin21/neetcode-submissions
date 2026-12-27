/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int low = 1, high = mountainArr.length() - 2, peak = 0;
        
        //find peak element
        while(low <= high){
            int m = (low + high) / 2;

            int left = mountainArr.get(m-1);
            int mid = mountainArr.get(m);
            int right = mountainArr.get(m+1);
            
            if(left < mid && mid < right)
                low = m+1;
            else if(left > mid && mid > right)
                high = m-1;
            else{
                peak = m;
                break;
            }
        }

        //search left portion of peak
        low = 0; 
        high = peak-1;
        while(low <= high){
            int mid = (low+high)/ 2;   
            int val = mountainArr.get(mid);

            if(val < target)
                low = mid+1;
            else if(val > target)
                high = mid-1;
            else
                return mid;            
        }

        //search right portion of peak
        low = peak;
        high = mountainArr.length() -1 ;

        while(low <= high){
            int mid = (low+high)/2;
            int val = mountainArr.get(mid);

            if(val > target)
                low = mid+1;
            else if(val < target)
                high = mid-1;
            else
                return mid;
        }

        return -1;
    }
}
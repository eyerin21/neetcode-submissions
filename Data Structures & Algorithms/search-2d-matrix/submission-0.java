class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int low = 0, high = m-1;
        while(low <= high){
            int mid = (low+high)/2;

            if(target > matrix[mid][n-1]){
                low = mid+1;
            }
            else if(target < matrix[mid][0]){
                high = mid-1;
            }
            else
                break;
        }
        if(low > high)
            return false;

        int row = (low+high)/2;
        low = 0;
        high = n-1;

        while(low <= high){
            int mid = (low+high)/2;
            if(target > matrix[row][mid])
                low = mid+1;
            else if(target < matrix[row][mid])
                high = mid-1;
            else    
                return true;
        }
        return false;
    }
}

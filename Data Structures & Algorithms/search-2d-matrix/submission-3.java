class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int numOfRows = matrix.length-1; //2
        int numOfCols = matrix[0].length-1; //3
        for(int i = 0; i<= numOfRows; i++) {
            if(matrix[i][numOfCols] < target) {
                continue;
            }
            int low = 0, high = numOfCols;
            while(low <= high){
                int mid = (low+high)/2;
                int midVal = matrix[i][(low+high)/2];
                if(midVal == target) {
                    return true;
                } else if(midVal < target){
                    low = mid+1;
                } else {
                    high = mid -1;
                }
            }
            return false;
        }
        return false;
    }
}

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
      Integer[][] dp = new Integer[m][n];
     return helper(matrix,target,0,matrix[0].length-1,dp);
    }

    private boolean helper(int[][]matrix,int target,int row, int col,Integer[][] dp){
        
        if(row >= matrix.length || col < 0) return false;
         int value = matrix[row][col];
        if(value == target) return true;

        if(value > target){
            return helper(matrix,target,row,col-1,dp);
        }
        return helper(matrix,target,row+1,col,dp);
    }
}
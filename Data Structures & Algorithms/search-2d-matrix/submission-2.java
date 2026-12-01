class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int ROWS = matrix.length;
        int COLS = matrix[0].length;
        int outMid;

        int outL = 0, outR = ROWS - 1;
        while (outL <= outR) {
            outMid = Math.floorDiv(outL + outR, 2);

            if (matrix[outMid][0] > target) {
                outR = outMid - 1;
            } else if (matrix[outMid][COLS - 1] < target) {
                outL = outMid + 1;
            } else {
                break;
            }
        }

        if (!(outL <= outR)) {
            return false;
        }

        outMid = Math.floorDiv(outL + outR, 2);
        int inL = 0;
        int inR = COLS - 1;
        int inMid;
        
        while (inL <= inR) {
            inMid = Math.floorDiv(inL + inR, 2);

            if (matrix[outMid][inMid] > target) {
                inR = inMid - 1;
            } else if (matrix[outMid][inMid] < target) {
                inL = inMid + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}

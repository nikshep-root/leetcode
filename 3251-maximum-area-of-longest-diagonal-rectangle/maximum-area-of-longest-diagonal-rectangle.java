class Solution {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        long max = -1;
        int maxArea = 0;
        for(int i =0;i<dimensions.length;i++){
            long length = dimensions[i][0];
            long width = dimensions[i][1];
            long diagSq = length*length + width*width;
            int area = (int) (length * width);
            if(diagSq > max || (diagSq == max && area > maxArea)){
                max = diagSq;
                maxArea = area;
            }
        }
        return maxArea;
    }
}
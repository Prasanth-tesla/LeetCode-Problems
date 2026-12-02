class Solution {
    public int titleToNumber(String columnTitle) {
        int n = columnTitle.length();
        int col = 0;

        for(int i = 0; i < n; i++) {
            col += (columnTitle.charAt(n - i - 1) - 'A' + 1) * Math.pow(26, i);
        }

        return col;
    }
}
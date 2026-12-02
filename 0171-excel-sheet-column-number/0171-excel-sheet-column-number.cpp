class Solution {
public:
    int titleToNumber(string columnTitle) {
        int n = columnTitle.size();
        int col = 0;

        for(int i = 0; i < n; i++)
            col += (columnTitle[n - i - 1] - '@') * pow(26, i);

        return col;
    }
};
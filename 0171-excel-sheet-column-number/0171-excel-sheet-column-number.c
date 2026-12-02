int titleToNumber(char* columnTitle) {
    int n, colNo = 0;
    for(n = 0; columnTitle[n] != '\0'; n++);

    for(int i = 0; i < n; i++)
        colNo += (columnTitle[n - i - 1] - '@') * pow(26, i);

    return colNo;
}
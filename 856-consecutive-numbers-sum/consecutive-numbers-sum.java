class Solution {
    public int consecutiveNumbersSum(int n) {
    //     int count = 1;

    // int sum = 0;

    // int left = 1;
  
    //   for (int right = 1; right <= (n / 2) + 1; right++) {
    //   sum += right;

    //   while (sum > n && left < right) {
    //     sum -= left;
    //     left++;
    //   }

    //   if (sum == n && right > left) {
    //     count++;
    //   }
    // }

     int count = 1; 
        for (long k = 2; k * (k - 1) / 2 < n; k++) {
            long remainder = n - (k * (k - 1)) / 2;

            if (remainder % k == 0) {
                count++;
            }
        }

        return count;
    }
}
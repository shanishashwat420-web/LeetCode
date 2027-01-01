class Solution {

    int sumDigits(int num) {
        if (num == 0) {
            return 0;
        }

        return (num % 10) + sumDigits(num / 10);
    }

    public int addDigits(int num) {

        // Base condition: single digit
        if (num < 10) {
            return num;
        }

        return addDigits(sumDigits(num));
    }
}
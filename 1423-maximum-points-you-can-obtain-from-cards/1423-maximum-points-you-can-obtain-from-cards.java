class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int totalPoint = 0;

        for (int num : cardPoints) {
            totalPoint += num;
        }

        if (k == n) return totalPoint;

        int windowSize = n - k;
        int windowPoints = 0;

        for (int i = 0; i < windowSize; i++) {
            windowPoints += cardPoints[i];
        }

        int minPoints = windowPoints;

        for (int i = windowSize; i < n; i++) {
            windowPoints += cardPoints[i] - cardPoints[i - windowSize];

            minPoints = Math.min(minPoints, windowPoints);
        }

        return totalPoint - minPoints;
    }
}
class Solution {
    public boolean canPlaceFlowers(int[] f, int n) {
        if (n <= 0) {
            return true;
        }
        for (int i = 0; i < f.length; i++) {
            if (f[i] == 0) {
                boolean emptyLeft = (i == 0) || (f[i - 1] == 0);
                boolean emptyRight = (i == f.length - 1) || (f[i + 1] == 0);
                if (emptyLeft && emptyRight) {
                    f[i] = 1;
                    n--;
                    if (n <= 0) {
                        return true;
                    }
                }
            }
        }

        return n <= 0;
    }
}
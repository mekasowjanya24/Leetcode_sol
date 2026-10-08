class Solution {
    public String nearestPalindromic(String n) {
        int len = n.length();
        long num = Long.parseLong(n);
        Set<Long> cands = new HashSet<>();

        cands.add((long) Math.pow(10, len - 1) - 1);
        cands.add((long) Math.pow(10, len) + 1);

        long prefix = Long.parseLong(n.substring(0, (len + 1) / 2));
        for (long p = prefix - 1; p <= prefix + 1; p++) {
            String s = String.valueOf(p);
            String half = (len % 2 == 0) ? s : s.substring(0, s.length() - 1);
            String rev = new StringBuilder(half).reverse().toString();
            cands.add(Long.parseLong(s + rev));
        }

        cands.remove(num);

        long best = -1;
        for (long c : cands) {
            if (c < 0) continue;
            if (best == -1
                || Math.abs(c - num) < Math.abs(best - num)
                || (Math.abs(c - num) == Math.abs(best - num) && c < best)) {
                best = c;
            }
        }
        return String.valueOf(best);
    }
}
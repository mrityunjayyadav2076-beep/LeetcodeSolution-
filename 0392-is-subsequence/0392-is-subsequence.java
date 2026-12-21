class Solution {
    public boolean isSubsequence(String s, String t) {
        int sLength = s.length();
        int tLength = t.length();
        int sPointer = 0;
        int tPointer = 0;
      
        while (sPointer < sLength && tPointer < tLength) {
            if (s.charAt(sPointer) == t.charAt(tPointer)) {
                sPointer++;
            }
            tPointer++;
        }

        return sPointer == sLength;
    }
}

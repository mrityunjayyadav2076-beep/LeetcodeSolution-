class Solution {
    public int minimumBuckets(String street) {
        int streetLength = street.length();
        int B = 0;
        for (int i = 0; i < streetLength; i++) {
            
            if (street.charAt(i) == 'H') {
                if (i + 1 < streetLength && street.charAt(i + 1) == '.') {
                    B++;
                    i += 2;
                } else if (i > 0 && street.charAt(i - 1) == '.') {
                    B++;
                } else {
                    return -1;
                }
            }
        }
      
        return B;
    }
}

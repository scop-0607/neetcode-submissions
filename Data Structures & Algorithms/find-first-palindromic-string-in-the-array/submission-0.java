class Solution {
    public String firstPalindrome(String[] words) {

        for(int i=0; i<words.length; i++)
        {
            String str = words[i];

            int start = 0;
            int end = words.length - 1;

            if(str.charAt(start) == str.charAt(end))
            {
                start++;
                end--;
            }
        }
        return str;
    }
}

class Solution {
    public String firstPalindrome(String[] words) {

        for(int i=0; i<words.length; i++)
        {
            String str = words[i];

            int start = 0;
            int end = str.length() - 1;

            while(start < end)
            {
            if(str.charAt(start) != str.charAt(end))
            {
                break;
            }
            start++;
            end--;
            }
            if( start == end)
            {
            return str;
            }
        }
        return "";
    }
}

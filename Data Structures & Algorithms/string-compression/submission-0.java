class Solution {
    public int compress(char[] chars) {


        int index = 0;
        for( int i=0; i<chars.length; i++)
        {
            char currentchar = chars[i];
            int count = 0;

            while( i<chars.length && chars[i] == currentchar)
            {
                i++;
                count++;
            }

            if( count > 1 )
            {
                chars[index++] = currentchar;
                String str = String.valueOf(count);
                for( int j=0; j<str.length(); j++)
                {
                    chars[index++] = str.charAt(j);
                }
            }
            else
            {
                chars[index++] = currentchar;
            }

            i--;
        }
        return index;
    }
}
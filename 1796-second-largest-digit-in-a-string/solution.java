class Solution {
    public int secondHighest(String s) {
        int max1=-1;
        int max2=-1;

        for(int i=0;i<s.length();i++)
        {
            if(!Character.isDigit(s.charAt(i)))
            {
                continue;
            }
            int ch=s.charAt(i)-'0';

            if(max1<ch)
            {
                max2=max1;
                max1=ch;
            }
            else if(ch<max1 &&  ch>max2)
            {
                max2=ch;
            }
        }

        if(max1==max2)
        {
            return -1;
        }

        return max2;
    }
}
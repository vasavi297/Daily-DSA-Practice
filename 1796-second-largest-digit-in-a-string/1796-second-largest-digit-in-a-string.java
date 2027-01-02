class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int max=-1;
        int secondmax=-1;
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
               int digit=ch-'0';
               if(digit>max)
               {
                secondmax=max;
                max=digit;
               }
               else if(digit<max&&digit>secondmax)
               {
                secondmax=digit;
               }
            }
        }
       return secondmax; 
    }
}
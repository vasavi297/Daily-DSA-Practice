class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>hm=new HashMap<>();
        List<Integer>count=new ArrayList<>();
        int n=s.length();
        for(int i=0;i<n;i++)
        {
          char ch=s.charAt(i);
          hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
         for (int val : hm.values()) {
            count.add(val);
        }
        int d=count.size()-k;
        if(d<=0)
        {
            return 0;
        }
        Collections.sort(count);

        int deletions = 0;
        for (int i = 0; i < d; i++) {
            deletions += count.get(i);
        }

        return deletions;
    }
}
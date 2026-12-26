class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>res=new ArrayList<>();
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<bulbs.size();i++)
        {
            hm.put(bulbs.get(i),hm.getOrDefault(bulbs.get(i),0)+1);
        }
        for(int key:hm.keySet())
        {
        if(hm.get(key)%2!=0)
        {
           res.add(key);
        }
        }
        Collections.sort(res);
        return res;  
    }
}
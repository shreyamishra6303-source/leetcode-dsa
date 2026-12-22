class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(map.containsKey(c))
            map.put(c,map.get(c)+1);
            else
            map.put(c,1);
        }
        
        int diff=map.size()-k;
        int count=0;
        if(map.size()==k)
        return 0;
        else
        {
           ArrayList<Integer> list = new ArrayList<>(map.values());
           Collections.sort(list);
           for(int i=0;i<diff;i++)
           {
             count+=list.get(i);
           }
        }
        return count;
    }
}
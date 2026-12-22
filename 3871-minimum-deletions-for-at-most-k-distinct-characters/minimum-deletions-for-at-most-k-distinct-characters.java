class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(map.containsKey(ch))
            map.put(ch,map.get(ch)+1);
            else
            map.put(ch,1);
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
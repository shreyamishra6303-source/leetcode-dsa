class Solution {
    public int secondHighest(String s) {
       ArrayList<Integer> list=new ArrayList<>();
       
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9')
            {
               list.add(ch-'0');
            }
        }
        Collections.sort(list);
        for(int i=list.size()-2;i>=0;i--)
        {
             if(list.get(i)<list.get(i+1))
             return list.get(i);
             
        }   
        return -1;
    }
}    
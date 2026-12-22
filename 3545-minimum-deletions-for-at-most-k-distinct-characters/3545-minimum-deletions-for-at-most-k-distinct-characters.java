class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map=new HashMap<>();
        char[] ch=s.toCharArray();
        for(int i=0;i<ch.length;i++)
        {
            map.put(ch[i],map.getOrDefault(ch[i],0)+1);
        }
        List<Integer>freq=new ArrayList<>(map.values());
        Collections.sort(freq);

        int deletion=0;


        for(int i=0;i<freq.size()-k;i++)
        {
            deletion+=freq.get(i);
        }
        
        return deletion;
    }
}
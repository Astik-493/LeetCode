class Solution {
    class Pair{
        String word;
        int freq;

        public Pair(String word,int freq){
            this.word = word;
            this.freq = freq;
        }
    }
    public List<String> topKFrequent(String[] words, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)-> {
        if(a.freq!=b.freq)
            return b.freq - a.freq;
        else
            return a.word.compareTo(b.word);
        });
        HashMap<String, Integer> map = new HashMap<>();
        List<String> ans = new ArrayList<>();

        for(String s: words)
            map.put(s, map.getOrDefault(s, 0) + 1);
        
        for (String key : map.keySet())
            pq.add(new Pair(key, map.get(key)));

        for(int i=0;i<k;i++)
            ans.add(pq.poll().word);
        
        return ans;
    }
}
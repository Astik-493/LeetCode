class CountIntervals {
    TreeMap<Integer,Integer> map;
    int count;
    public CountIntervals() {
        map = new TreeMap<>();
        count = 0;
    }
    
    public void add(int left, int right) {
         Integer start = map.floorKey(left);

        if (start != null && map.get(start) >= left) {
            right = Math.max(right, map.get(start));
            left = start;

            count -= map.get(start) - start + 1;
            map.remove(start);
        }

        start = map.ceilingKey(left);

        while (start != null && start <= right) {
            right = Math.max(right, map.get(start));

            count -= map.get(start) - start + 1;
            map.remove(start);

            start = map.ceilingKey(left);
        }
        map.put(left,right);
        count+= right - left + 1;
    }
    
    public int count() {
        return count;
    }
}

/**
 * Your CountIntervals object will be instantiated and called as such:
 * CountIntervals obj = new CountIntervals();
 * obj.add(left,right);
 * int param_2 = obj.count();
 */
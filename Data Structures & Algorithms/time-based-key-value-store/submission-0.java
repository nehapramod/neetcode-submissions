class Entry{
    private int time;
    private String value;
    public Entry(int time, String value){
        this.time = time;
        this.value = value;
    }
}
class TimeMap {
    private HashMap<String, List<Entry>> map;
    
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            map.put(key, new ArrayList<Entry>());
        }
        map.get(key).add(new Entry(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        List<Entry> list = map.get(key);
        if(list == null) return "";
        
        int l = 0, r = list.size()-1;
        while(l<=r){
            int mid = (l+r)/2;
            if(list.get(mid).time == timestamp) return list.get(mid).value;
            else if(list.get(mid).time < timestamp){
                l = mid+1;
            } else{
                r = mid-1;
            }
        }
        if(r>=0){
            return list.get(r).value;
        } else {
            return "";
        }
    }
}

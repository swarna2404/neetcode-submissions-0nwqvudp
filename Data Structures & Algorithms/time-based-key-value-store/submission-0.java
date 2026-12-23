class TimeMap {
    String value;
    int timestamp;
    TimeMap(String value,int timestamp){
        this.value=value;
        this.timestamp=timestamp;
    }
    HashMap<String,List<TimeMap>>map;
    public TimeMap() {
        map=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new TimeMap(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key))return "";
        List<TimeMap>val=map.get(key);
        int left=0;
        int right=val.size()-1;
        int ans=-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(val.get(mid).timestamp<=timestamp){
                ans=mid;
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        if(ans==-1)return "";
        else return val.get((ans)).value;
    }
}

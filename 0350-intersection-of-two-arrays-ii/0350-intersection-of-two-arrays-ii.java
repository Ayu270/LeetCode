class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i: nums1){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        ArrayList<Integer> a = new ArrayList<>();
        for(int i: nums2){
            if(map.containsKey(i)){
                a.add(i);
                int x = map.get(i);
                x=x-1;
                if(x==0){
                    map.remove(i);
                } else {
                    map.put(i,x);
                }
            }
        }
        int ans [] = new int[a.size()];
        int c=0;
        for(int i:a){
            ans[c++]=i;
        }
        return ans;
    }
}
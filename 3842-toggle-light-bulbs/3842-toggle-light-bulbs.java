class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean a [] = new boolean[101];
        for(int x:bulbs){
            a[x]=!a[x];
        }
        List<Integer> list = new ArrayList<>();
        for(int i=1; i<=100; i++){
            if(a[i])
              list.add(i);
        }
        return list;
    }
}
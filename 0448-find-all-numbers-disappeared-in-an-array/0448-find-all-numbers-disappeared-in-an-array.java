class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Arrays.sort(nums);
        int s = nums.length;
        HashSet<Integer> set= new HashSet<>();
        for(int i=0; i<s; i++){
            if(!set.contains(nums[i])){
                set.add(nums[i]);
            }
        }
        List<Integer> a = new ArrayList<>();
        for(int i=1; i<=s; i++){
            if(!set.contains(i)){
               a.add(i);
            }
        }
        return a;
    }
}
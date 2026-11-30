class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n+1];
        Map<Integer, Integer> map = new HashMap<>();
        int ans = 0;

        for(int i=0; i<n; ++i){
            prefix[i+1] = prefix[i] + nums[i];
        }

        map.put(0, 1);
        for(int i=0; i<n; ++i){
            ans += map.getOrDefault(prefix[i+1] - k, 0);
            map.put(prefix[i+1], map.getOrDefault(prefix[i+1], 0) + 1);
        }

        return ans;
    }
}
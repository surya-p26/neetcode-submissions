class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        for(int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];

        for(int key : map.keySet()) {
            int freq = map.get(key);

            if(bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }

            bucket[freq].add(key);
        }

        int[] res = new int[k];
        int a = 0;

        for(int i = bucket.length - 1; i >= 0 && a < k; i--) {
            if(bucket[i] != null) {
                for(int x : bucket[i]) {
                    res[a++] = x;

                    if(a == k) {
                        break;
                    }
                }
            }
        }

        return res;
    }
}
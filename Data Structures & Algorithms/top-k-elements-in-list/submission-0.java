class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer>[] bucket = new List[nums.length+1];
        for(int i : nums){
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        for(Integer i : map.keySet()){
            if(bucket[map.get(i)]==null){
                bucket[map.get(i)] = new ArrayList<>();
            }
            bucket[map.get(i)].add(i);
        }
        int count = 0;
        int[] ans = new int[k];
        for(int i=bucket.length-1; i>=0 && count<k; i--){
            if(bucket[i]!=null){
                for(int num : bucket[i]){
                    ans[count] = num;
                    count++;
                    if(count==k){
                        break;
                    }
                }
            }
        }
        return ans;
    }
}

class Solution {
      public int[] topKFrequent(int[] nums, int k) {

                Map<Integer , Integer> count = new HashMap<>();
                for(int num:nums){
                    count.put(num,count.getOrDefault(num,0)+1);
                }
                //bucket sort 
                // frequencies identified by their index
            
               List<Integer>[] buckets = new List[nums.length+1];
                for(int c : count.keySet()){
                    int frequncy = count.get(c);
                    if(buckets[frequncy]==null){
                        buckets[frequncy]  = new ArrayList<>();
                    }
                    buckets[frequncy].add(c);
                }
                int[] result = new int[k];
                
                for(int i=buckets.length-1 , index=0; i>0 && index <k;i--){
                    if(buckets[i] != null){
                        List<Integer> elements = buckets[i];
                        for(int j : elements){
                            result[index]=j;
                            index++;
                        }
                    }
                }
                
                return result;

        }
}

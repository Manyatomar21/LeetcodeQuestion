class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> small= new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> large= new PriorityQueue<>();
        Map <Integer, Integer> late= new HashMap<>();
        int[] sizes= new int[2];
        double[] output= new double[nums.length-k+1];
        for(int i=0; i<k; i++){
            if(small.isEmpty() || nums[i] <= small.peek()){
                small.offer(nums[i]);
                sizes[0]++;
            } else{
                large.offer(nums[i]);
                sizes[1]++;
            }
            balance(small, large, sizes, late);
        }
        output[0]= getMedian(small, large, k);
        for(int i=k; i<nums.length; i++){
            int going= nums[i-k];
            int coming= nums[i];
            if(coming<small.peek()){
                small.offer(coming);
                sizes[0]++;
            } else{
                large.offer(coming);
                sizes[1]++;
            }
            late.put(going, late.getOrDefault(going,0)+1);
            if(going<=small.peek()){
                sizes[0]--;
                if(going== small.peek()){
                    remove(small, late);
                }
            } else{
                sizes[1]--;
                if(!large.isEmpty() && going== large.peek()){
                    remove(large, late);
                }
            }
            balance(small, large, sizes, late);
            output[i-k+1]=getMedian(small, large, k);
        }
        return output;
    }
    private void balance(PriorityQueue<Integer> small, PriorityQueue<Integer> large, int[]sizes, Map<Integer, Integer> late){
        if(sizes[0]> sizes[1]+1){
            large.offer(small.poll());
            sizes[0]--;
            sizes[1]++;
            remove(small, late);
        } else if(sizes[0]< sizes[1]){
            small.offer(large.poll());
            sizes[0]++;
            sizes[1]--;
            remove(large, late);
        }
    }
    private void remove(PriorityQueue<Integer> heap, Map<Integer, Integer> late){
        while(!heap.isEmpty()){
            int num= heap.peek();
            if(!late.containsKey(num)){
                break;
            }
            heap.poll();
            int value= late.get(num);
            if(value==1){
                late.remove(num);
            } else{
                late.put(num, value-1);
            }
        }
    }
    private double getMedian(PriorityQueue<Integer> small, PriorityQueue<Integer> large, int k){
        if(k%2==1){
            return small.peek();
        }
        return ((long) small.peek()+large.peek())/2.0;
    }
}
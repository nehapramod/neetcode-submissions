class Solution {
    private Random rand = new Random();
    public int findKthLargest(int[] nums, int k) {
        int l=0, r=nums.length-1;
        return select(nums, l, r, nums.length-k);
    }

    private int select(int[] nums, int l, int r, int k){
        int pivot = nums[l+ rand.nextInt(r-l+1)];
        int lt = l, gt = r, i=l;
        while(i<=gt){
            if(nums[i] < pivot) swap(nums, i++, lt++);
            else if(nums[i] > pivot) swap(nums, gt--,i);
            else i++;
        }
        if(k < lt) return select(nums, l, lt-1, k);
        else if(k > gt) return select(nums, gt+1, r, k);
        else return pivot;
    }

    private void swap(int[] nums, int a, int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
}

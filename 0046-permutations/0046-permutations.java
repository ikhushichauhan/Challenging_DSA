class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean used[] = new boolean[nums.length];
        generate(used, nums, new ArrayList<>(), res);
        return res;
        
    }

    private void generate(boolean used[], int nums[], List<Integer> curr, List<List<Integer>> res){
        if(curr.size()==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i = 0; i<nums.length; i++){
            if (used[i]) continue;
            used[i] = true;
            curr.add(nums[i]);
            generate(used, nums, curr, res);
            curr.remove(curr.size()-1);
            used[i] = false;
        }
    }
}
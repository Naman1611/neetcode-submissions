class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        generateSubsets(0, nums, temp, res);
        return res;
    }

    void generateSubsets(int index, int[] nums, List<Integer> temp, List<List<Integer>> res){
        if(index == nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[index]);
        generateSubsets(index+1, nums, temp, res);

        temp.remove(temp.size() - 1);

        generateSubsets(index+1, nums, temp, res);
    }
}


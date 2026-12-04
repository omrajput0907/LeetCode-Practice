class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        ArrayList li2 = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            int j = i + 1, k = n - 1;
             if (i > 0 && nums[i] == nums[i - 1]) {
                    continue;
                }
            while (j < k) {
               
                if (nums[i] + nums[j] + nums[k] == 0 && i != j && i != k && j != k) {
                    ArrayList li = new ArrayList<>();
                    li.add(nums[i]);
                    li.add(nums[j]);
                    li.add(nums[k]);
                    li2.add(li);
                    j++;
                    k--;
                    while (j < k &&
                            nums[j] == nums[j - 1]) {
                        j++;
                    }
                    while (j < k &&
                            nums[k] == nums[k + 1]) {
                        k--;
                    }

                }
                else if (nums[i] + nums[j] + nums[k] >= 0) {
                    k--;
                } else {
                    j++;
                }
            }
        }

        return li2;
    }
}
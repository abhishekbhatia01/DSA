class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, ans, new ArrayList<>(), new boolean[nums.length]);

        return ans;
    }

    public void solve(int[] arr, List<List<Integer>> ans, List<Integer> curr, boolean[] vis){
        if(curr.size() == arr.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=0; i<arr.length; i++){
            if(vis[i]){
                continue;
            }

            vis[i] = true;
            curr.add(arr[i]);
            solve(arr, ans, curr, vis);
            curr.remove(curr.size()-1);
            vis[i] = false;
        }
    }
}
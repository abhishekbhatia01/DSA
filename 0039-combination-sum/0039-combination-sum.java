class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(candidates, target, ans, 0, new ArrayList<>());

        return ans;
    }

    public void solve(int[] candidates, int tar, List<List<Integer>> ans, int s, List<Integer> curr){
        if(tar == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }

        if(tar < 0) return;

        for(int i=s; i<candidates.length; i++){
            curr.add(candidates[i]);
            solve(candidates, tar-candidates[i], ans, i, curr);
            curr.remove(curr.size()-1);
        }
    }
}
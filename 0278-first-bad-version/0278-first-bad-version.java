/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=0, r=n;
        int ans = -1;

        while(l<=r){
            int mid = l+(r-l)/2;

            boolean faulty = isBadVersion(mid);

            if(faulty == true){
                ans = mid;
                r = mid-1;
            }
            else if(faulty == false){
                l = mid+1;
            }
        }

        return ans;
    }
}
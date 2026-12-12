// class Solution {
//     public long maxProduct(int[] nums) {
//         int max = Integer.MIN_VALUE;
//         int max2 = Integer.MIN_VALUE;
//         int maxind =0;
//         for(int i=0;i<nums.length;i++){
//             max = Math.max(Math.abs(nums[i],max));
//             maxind = i;
//         }
//         for(int j=0;j<nums.length;j++){
//             if(j==maxind)continue;
//             max2 = Math.max(Math.abs(nums[j],max2));
//         }
//         return (max*max2*100000);
//     }
// }

class Solution {
    public long maxProduct(int[] nums) {
        int maxi1 = Integer.MIN_VALUE, maxi2 = Integer.MIN_VALUE;
        for (int it : nums) {
            it = Math.abs(it);              // Only the magnitude matters
            if (it > maxi1) {
                maxi2 = maxi1;              // Old largest becomes second largest
                maxi1 = it;
            } else if (it > maxi2) {
                maxi2 = it;
            }
        }
        return (long) maxi1 * 100000L * maxi2;  // 64-bit multiplication avoids overflow
    }
}
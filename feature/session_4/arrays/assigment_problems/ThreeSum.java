public class ThreeSum {

    static int[][] threeSum(int[] nums){
        java.util.Arrays.sort(nums);
        java.util.List<int[]> out=new java.util.ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
            if(i>0&&nums[i]==nums[i-1])continue;
            int l=i+1,r=nums.length-1;
            while(l<r){
                int sum=nums[i]+nums[l]+nums[r];
                if(sum==0){
                    out.add(new int[]{nums[i],nums[l],nums[r]});
                    int lv=nums[l],rv=nums[r];
                    while(l<r&&nums[l]==lv)l++;
                    while(l<r&&nums[r]==rv)r--;
                } else if(sum<0)l++; else r--;
            }
        }
        return out.toArray(new int[0][]);
    }
    public static void main(String[] args){
        int[][] r=threeSum(new int[]{-1,0,1,2,-1,-4});
        for(int[] x:r)System.out.println(java.util.Arrays.toString(x));
    }

}

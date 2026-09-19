public class RotateArray {

    static int[] rotateArray(int[] nums,int k){
        int n=nums.length;k%=n;int[] r=new int[n];
        for(int i=0;i<n;i++)r[(i+k)%n]=nums[i];
        return r;
    }
    public static void main(String[] args){System.out.println(java.util.Arrays.toString(rotateArray(new int[]{1,2,3,4,5,6,7},3)));}

}

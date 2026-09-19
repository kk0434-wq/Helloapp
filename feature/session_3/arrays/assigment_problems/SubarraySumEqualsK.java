public class SubarraySumEqualsK {

    static int subarraySum(int[] nums,int k){
        java.util.HashMap<Integer,Integer> freq=new java.util.HashMap<>();freq.put(0,1);
        int sum=0,count=0;
        for(int x:nums){sum+=x;count+=freq.getOrDefault(sum-k,0);freq.put(sum,freq.getOrDefault(sum,0)+1);}
        return count;
    }
    public static void main(String[] args){System.out.println(subarraySum(new int[]{1,1,1},2));}

}

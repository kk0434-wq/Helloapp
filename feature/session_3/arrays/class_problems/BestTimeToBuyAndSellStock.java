public class BestTimeToBuyAndSellStock {

    static int maxProfit(int[] prices){
        int min=prices[0],best=0;
        for(int p:prices){min=Math.min(min,p);best=Math.max(best,p-min);}
        return best;
    }
    public static void main(String[] args){System.out.println(maxProfit(new int[]{7,1,5,3,6,4}));}

}

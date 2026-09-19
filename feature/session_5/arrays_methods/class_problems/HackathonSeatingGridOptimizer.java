public class HackathonSeatingGridOptimizer {

    static double rowAverage(int[] row){double s=0;for(int x:row)s+=x;return row.length==0?0:s/row.length;}
    static String classifyRows(int[][] grid,int threshold){
        StringBuilder out=new StringBuilder();
        for(int i=0;i<grid.length;i++){
            if(i>0)out.append(" | ");
            out.append("Row ").append(i).append(": ").append(rowAverage(grid[i])>=threshold?"Buzzing Zone":"Quiet Zone");
        }
        return out.toString();
    }
    public static void main(String[] args){
        System.out.println(classifyRows(new int[][]{{40,50,45},{85,90,95},{30,20,25}},60));
    }

}

public class MatchDayGridAnalyzer {

    static double rowAverage(int[] row){double s=0;for(int x:row)s+=x;return row.length==0?0:s/row.length;}
    static String classifyMatches(int[][] runs,int threshold){
        StringBuilder out=new StringBuilder();
        for(int i=0;i<runs.length;i++){if(i>0)out.append(" | ");out.append("Match ").append(i).append(": ").append(rowAverage(runs[i])>=threshold?"Power Surge":"Normal");}
        return out.toString();
    }
    public static void main(String[] args){System.out.println(classifyMatches(new int[][]{{4,6,8},{10,12,14},{2,3,1}},8));}

}

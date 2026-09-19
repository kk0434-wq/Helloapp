public class FantasyLeagueAutoDraftRankingEngine {

    static class Player implements Comparable<Player>{
        String name;int matchesPlayed;double battingAverage;boolean injured;
        Player(String name,int matchesPlayed,double battingAverage,boolean injured){
            this.name=name;this.matchesPlayed=matchesPlayed;this.battingAverage=battingAverage;this.injured=injured;
        }
        double points(){return matchesPlayed*2.0+battingAverage;}
        public int compareTo(Player other){return Double.compare(other.points(),points());}
    }
    static boolean isDraftable(int matchesPlayed){return matchesPlayed>=10;}
    static boolean isDraftable(int matchesPlayed,boolean injured){return matchesPlayed>=5&&!injured;}
    static String draftAndRank(Player[] players){
        java.util.ArrayList<Player> list=new java.util.ArrayList<>();
        for(Player p:players)if(isDraftable(p.matchesPlayed)||isDraftable(p.matchesPlayed,p.injured))list.add(p);
        Player[] a=list.toArray(new Player[0]);java.util.Arrays.sort(a);
        StringBuilder out=new StringBuilder();
        for(int i=0;i<a.length;i++){if(i>0)out.append(" | ");out.append(i+1).append(". ").append(a[i].name);}
        return out.toString();
    }
    public static void main(String[] args){
        System.out.println(draftAndRank(new Player[]{
            new Player("Virat",15,48,false),new Player("Rahul",7,55,false),
            new Player("Sameer",3,60,false),new Player("Dev",12,20,true)}));
    }

}

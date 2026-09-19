public class PlacementDriveShortlistingRankingEngine {

    static class Candidate implements Comparable<Candidate>{
        String name; double cgpa; int codingScore;
        Candidate(String name,double cgpa,int codingScore){this.name=name;this.cgpa=cgpa;this.codingScore=codingScore;}
        double composite(){return cgpa*10+codingScore;}
        public int compareTo(Candidate other){return Double.compare(other.composite(),composite());}
    }
    static boolean isEligible(double cgpa){return cgpa>=8.0;}
    static boolean isEligible(double cgpa,int codingScore){return cgpa>=7.0&&codingScore>=60;}
    static String shortlistAndRank(Candidate[] candidates){
        java.util.ArrayList<Candidate> list=new java.util.ArrayList<>();
        for(Candidate c:candidates)if(isEligible(c.cgpa)||isEligible(c.cgpa,c.codingScore))list.add(c);
        Candidate[] a=list.toArray(new Candidate[0]);java.util.Arrays.sort(a);
        StringBuilder out=new StringBuilder();
        for(int i=0;i<a.length;i++){if(i>0)out.append(" | ");out.append(i+1).append(". ").append(a[i].name).append(" (").append(a[i].composite()).append(")");}
        return out.toString();
    }
    public static void main(String[] args){
        System.out.println(shortlistAndRank(new Candidate[]{
            new Candidate("Aisha",8.2,40),new Candidate("Rohit",6.8,65),
            new Candidate("Meena",6.0,90),new Candidate("Karan",7.5,20)}));
    }

}

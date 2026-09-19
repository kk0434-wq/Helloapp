public class FantasyTeamScoreMultiplier {

    static void applyMultipliers(double[] s,int captainIndex,int viceCaptainIndex){
        s[captainIndex]*=2.0;s[viceCaptainIndex]*=1.5;
    }
    public static void main(String[] args){double[] s={40,55,30,62};applyMultipliers(s,1,3);System.out.println(java.util.Arrays.toString(s));}

}

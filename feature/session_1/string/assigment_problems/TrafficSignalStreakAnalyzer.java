public class TrafficSignalStreakAnalyzer {

    static void findLongestStreak(String signalLog) {
        if(signalLog.isEmpty()){System.out.println("Empty signal log");return;}
        char best=signalLog.charAt(0), current=best; int bestLen=1,currentLen=1;
        for(int i=1;i<signalLog.length();i++){
            if(signalLog.charAt(i)==current) currentLen++;
            else { current=signalLog.charAt(i); currentLen=1; }
            if(currentLen>bestLen){bestLen=currentLen;best=current;}
        }
        System.out.println("Longest Streak: '"+best+"' repeated "+bestLen+" times");
    }
    public static void main(String[] args){findLongestStreak("RRGGGYRR");}

}

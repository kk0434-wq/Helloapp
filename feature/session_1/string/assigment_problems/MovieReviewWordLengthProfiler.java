public class MovieReviewWordLengthProfiler {

    static void classifyWordLengths(String review){
        int shortCount=0,medium=0,longCount=0;
        for(String word:review.trim().split("\\s+")){
            String w=word.replaceAll("[^A-Za-z]","");
            int n=w.length();
            if(n>=1 && n<=4) shortCount++;
            else if(n<=8) medium++;
            else if(n>=9) longCount++;
        }
        System.out.println("Short: "+shortCount+" | Medium: "+medium+" | Long: "+longCount);
    }
    public static void main(String[] args){
        classifyWordLengths("This movie was absolutely fantastic and thrilling");
    }

}

public class TypingSpeedAccuracyChecker {

    static void checkTypingAccuracy(String original,String typed) {
        int total=Math.min(original.length(),typed.length()), matched=0, first=-1;
        for(int i=0;i<total;i++){
            if(original.charAt(i)==typed.charAt(i)) matched++;
            else if(first==-1) first=i;
        }
        double accuracy=original.length()==0?100.0:matched*100.0/original.length();
        if(original.length()!=typed.length() && first==-1) first=total;
        if(first==-1) System.out.printf("Matched: %d/%d | Accuracy: %.2f%% | No Mismatches%n",matched,original.length(),accuracy);
        else {
            char a=first<original.length()?original.charAt(first):'-';
            char b=first<typed.length()?typed.charAt(first):'-';
            System.out.printf("Matched: %d/%d | Accuracy: %.2f%% | First Mismatch at position %d ('%c' vs '%c')%n",
                    matched,original.length(),accuracy,first+1,a,b);
        }
    }
    public static void main(String[] args){checkTypingAccuracy("hello world","hello worlt");}

}

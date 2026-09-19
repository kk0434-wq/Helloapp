public class FirstNonRepeatingCharacter {

    static char findFirstNonRepeatingChar(String text) {
        for(int i=0;i<text.length();i++){
            char c=text.charAt(i);
            int count=0;
            for(int j=0;j<text.length();j++) if(text.charAt(j)==c) count++;
            if(count==1) return c;
        }
        return '\0';
    }
    public static void main(String[] args) {
        String text="swiss";
        char c=findFirstNonRepeatingChar(text);
        System.out.println(c=='\0' ? "No non-repeating character" :
                "First Non-Repeating Character: '"+c+"'");
    }

}

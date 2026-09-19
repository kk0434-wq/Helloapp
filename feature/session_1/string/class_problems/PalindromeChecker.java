public class PalindromeChecker {

    static boolean isPalindromeIterative(String text) {
        for(int l=0,r=text.length()-1;l<r;l++,r--)
            if(text.charAt(l)!=text.charAt(r)) return false;
        return true;
    }
    static boolean isPalindromeRecursive(String text) {
        return recursive(text,0,text.length()-1);
    }
    static boolean recursive(String s,int l,int r) {
        if(l>=r) return true;
        if(s.charAt(l)!=s.charAt(r)) return false;
        return recursive(s,l+1,r-1);
    }
    static boolean isPalindromeArrayReversal(String text) {
        char[] a=text.toCharArray();
        for(int l=0,r=a.length-1;l<r;l++,r--){ char t=a[l];a[l]=a[r];a[r]=t; }
        return new String(a).equals(text);
    }
    public static void main(String[] args) {
        String text="madam";
        System.out.println("Iterative: "+(isPalindromeIterative(text)?"Palindrome":"Not Palindrome"));
        System.out.println("Recursive: "+(isPalindromeRecursive(text)?"Palindrome":"Not Palindrome"));
        System.out.println("Array Reversal: "+(isPalindromeArrayReversal(text)?"Palindrome":"Not Palindrome"));
    }

}

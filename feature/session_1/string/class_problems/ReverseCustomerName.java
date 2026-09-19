public class ReverseCustomerName {

    static String reverseCustomerName(String customerName) {
        StringBuilder sb=new StringBuilder();
        for(int i=customerName.length()-1;i>=0;i--) sb.append(customerName.charAt(i));
        return sb.toString();
    }
    public static void main(String[] args) {
        String original="Sunil";
        System.out.println("Original Name: "+original);
        System.out.println("Reversed Name: "+reverseCustomerName(original));
    }

}

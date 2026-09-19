public class WarehouseInventoryBalancer {

    static void analyzeInventory(int[] a,int[] b){
        int sa=0,sb=0; for(int x:a)sa+=x; for(int x:b)sb+=x;
        int max=Integer.MIN_VALUE, section=0,index=-1;
        for(int i=0;i<a.length;i++) if(a[i]>max){max=a[i];section=1;index=i;}
        for(int i=0;i<b.length;i++) if(b[i]>max){max=b[i];section=2;index=i;}
        String status=sa==sb?"Balanced":"Not Balanced";
        System.out.println("Section A Total: "+sa+" | Section B Total: "+sb+
                " | Status: "+status+" | Highest Quantity: "+max+
                " (Section "+(section==1?"A":"B")+", Item "+(index+1)+")");
    }
    public static void main(String[] args){analyzeInventory(new int[]{20,15,30},new int[]{25,10,30});}

}

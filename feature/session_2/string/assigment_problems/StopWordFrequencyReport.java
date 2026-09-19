public class StopWordFrequencyReport {

    static void printFilteredWordFrequency(String feedback){
        String cleaned=feedback.toLowerCase().replace(".", "").replace(",", "");
        String[] stop={"the","was","and","a","is","of","in"};
        java.util.HashMap<String,Integer> map=new java.util.HashMap<>();
        for(String word:cleaned.trim().split("\\s+")){
            boolean skip=false;
            for(String s:stop)if(word.equals(s)){skip=true;break;}
            if(!skip && !word.isEmpty())map.put(word,map.getOrDefault(word,0)+1);
        }
        java.util.List<java.util.Map.Entry<String,Integer>> list=new java.util.ArrayList<>(map.entrySet());
        list.sort((a,b)->Integer.compare(b.getValue(),a.getValue()));
        for(var e:list)System.out.println(e.getKey()+": "+e.getValue());
    }
    public static void main(String[] args){
        printFilteredWordFrequency("The mentor was great, the session was great and clear.");
    }

}

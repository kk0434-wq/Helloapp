public class CsvStudentRecordParser {

    static void parseStudentRecord(String csvLine){
        String[] f=csvLine.split(",");
        if(f.length!=3){System.out.println("Invalid Record");return;}
        System.out.println("Name: "+f[0]+" | Roll No: "+f[1]+" | Dept: "+f[2]);
    }
    public static void main(String[] args){parseStudentRecord("Ananya Verma,RA2211003010123,CSE");}

}

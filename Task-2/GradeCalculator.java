import java.util.*;
public class GradeCalculator {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subjects");
        int num = sc.nextInt();
        int sum = 0, avg = 0;
        String grade = "";
        String subjects[] = new String[num];
        int marks[] = new int[num];
        sc.nextLine();
        for(int i=0; i<num; i++) {
            int n = i;
            System.out.println("Enter the name of subject "+(n+1));
            subjects[i] = sc.nextLine();
        }
        for(int i=0; i<num; i++) {
            System.out.println("Enter the marks for "+subjects[i]+" (Out of 100)");
            marks[i] = sc.nextInt();
        }
        for(int i=0; i<num; i++) {
            sum += marks[i];
        }
        avg = sum/num;
        if(avg>90) {
            grade = "A+";
        }
        else if(avg<=89 && avg>=80) {
            grade = "A";
        }
        else if(avg<=79 && avg>=70) {
            grade = "B";
        }
        else if(avg<=69 && avg>=60) {
            grade = "C";
        }
        else if(avg<=59 && avg>=50) {
            grade = "D";
        }
        else if(avg<=59 && avg>=50) {
            grade = "E";
        }
        else {
            grade = "F";
        }
        System.out.println("Total marks : "+sum);
        System.out.println("Average Percentage : "+avg+"%");
        System.out.println("Grade : "+grade);
        sc.close();
    }
}

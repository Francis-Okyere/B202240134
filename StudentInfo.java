import java.util.Scanner;

public class StudentInfo {
    static void main() {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter Full NAME: ");
        String name = input.nextLine();

        System.out.println("Enter Student Index Number: ");
        String index = input.nextLine();

        System.out.println("Enter student Age: ");
        byte age = input.nextByte();
        input.nextLine();
        System.out.println("Enter Gender (Male / Female): ");
        String gender = input.nextLine();

        System.out.println("Enter Department: ");
        String department = input.nextLine();

        System.out.println("Enter Level: ");
        short level = input.nextShort();

        System.out.println("Enter GPA: ");
        float gpa = input.nextFloat();
        
        //AGE CONDITION 
        String adultStatus;
        if (age>=18){
            adultStatus = "YES";
        } 
        else {
            adultStatus = "NO";
        }
        // GPA CLASSIFICATION

          String academicClass;
        if(gpa >= 3.5 && gpa <= 4.0){
            academicClass = "First Class";
        } else if (gpa >= 3.0) {
            academicClass = "Second Class Upper";
        } else if (gpa>=2.5) {
            academicClass = "Second Class Lower";
        }
        else {
            academicClass ="PASS";
        }
        //OUTPUT
        System.out.println("STUDENT INFORMATION SYSTEM");
        System.out.println("NAME: " + name);
        System.out.println("INDEX NUMBER: " + index);
        System.out.println("AGE: "+age );
        System.out.println("GENDER: " + gender);
        System.out.println("DEPARTMENT: "+ department);
        System.out.println("LEVEL: "+ level);
        System.out.println("GPA: "+ gpa);
        System.out.println("Adult Status: "+ adultStatus);
        System.out.println("Academic Class: "+ academicClass);

    }  
    
}   

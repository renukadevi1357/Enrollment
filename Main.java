import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        StudentInterface student1 = new Student(3, "Online" );
        StudentInterface student2 = new Student();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your duration");
        BigInteger duration = new BigInteger(sc.nextLine());
        System.out.println("Enter your CourseType");
        String inputcourseType = sc.nextLine();

        student2.setDuration(duration.intValue());
        student2.setCourseType(inputcourseType);



        if (student1.getCourseType() == "Online") {
            CourseInterface oc = new OnlineCourse(12345, 1000,student1);
           student1.setOc(oc);
           oc.enroll();
           System.out.println("STUDENT1:");
           System.out.println(student1.getOc().getFee());

        } else {
            CourseInterface fc = new OfflineCourse(19875, 500,student2);
            student2.setFc(fc);
            fc.enroll();
            System.out.println("STUDENT1:");
            System.out.println(student1.getFc().getFee());
        }
        if (student2.getCourseType() =="Online"){
            CourseInterface oc = new OnlineCourse(12345, 1000,student1);
            student1.setOc(oc);
            oc.enroll();
            System.out.println("STUDENT2:");
            System.out.println(student2.getOc().getFee());
        }
        else {
            CourseInterface fc = new OfflineCourse(19875, 500,student2);
            student2.setFc(fc);
            fc.enroll();
            System.out.println("STUDENT2:");

            System.out.println(student2.getFc().getFee());

        }

    }
}
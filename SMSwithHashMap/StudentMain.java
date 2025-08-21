package Assignment8.SMSwithHashMap;

import java.util.Scanner;

public class StudentMain {

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        StudentManagment sm=new StudentManagementImpl();

        while(true)
        {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice=sc.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.println("Enter roll number: ");
                    int rollno=sc.nextInt();
                    System.out.println("Enter name: ");
                    String name=sc.next();
                    System.out.println("Enter subject: ");
                    String subject=sc.next();
                    String address=sc.next();
                    Student stu=new Student(rollno, name, subject, address);
                    sm.addStudent(stu);
                    break;

                case 2:
                    sm.viewStudent();
                    break;

                case 3:
                    System.out.println("Enter roll number to update: ");
                    int updateId=sc.nextInt();

                    if(sm.findStudent(updateId)!=null)
                    {
                        System.out.println("Enter new roll number: ");
                        int newRollno=sc.nextInt();
                        System.out.println("Enter new Name: ");
                        String newName=sc.next();
                        System.out.println("Enter new subject: ");
                        String newSubject=sc.next();
                        System.out.println("Enter new address: ");
                        String newAddress=sc.next();
                        Student newStu=new Student(newRollno, newName, newSubject, newAddress);
                        sm.addStudent(newStu);
                    }
                    else
                    {
                        System.out.println("Student not found! ");
                    }
                    break;

                case 4:
                    System.out.println("Enter roll number to delete: ");
                    int deleteId=sc.nextInt();
                    sm.deleteStudent(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting the system.");
                    return;

                default:
                    System.out.println("Invalid choice. try again!");
            }
 }
}


}

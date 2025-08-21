package Assignment8.SMSwithHashMap;

import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class StudentManagementImpl implements StudentManagment{

    private Map<Integer, Student> hm=new HashMap<>();
    @Override
    public void addStudent(Student stu)
    {
        if(hm.containsKey(stu.getRollno()))
        {
            System.out.println("Student already presents with this roll number.");
        }
        else
        {
            hm.put(stu.getRollno(), stu);
        }
    }

    @Override
    public void viewStudent()
    {
        if(hm.isEmpty())
        {
            System.out.println("No students found!");
        }
        else
        {
            for(Student s:hm.values())
            {
                System.out.println(s);
            }
        }
    }

    @Override
    public void updateStudent(int stuRollno)
    {
        Student stu=findStudent(stuRollno);
        if(stu!=null)
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter new name: ");
            stu.setName(sc.next());
            System.out.println("Enter new rollno: ");
            stu.setRollno(sc.nextInt());
            System.out.println("Enter new subject: ");
            stu.setSubject(sc.next());
            System.out.println("Enter new Address: ");
            stu.setAddress(sc.next());
        }
    }

    @Override
    public void deleteStudent(int stuRollno)
    {
        Student stu=findStudent(stuRollno);
        if(stu!=null)
        {
            hm.remove(stuRollno);
            System.out.println("Student details deleted successfully!");
        }
        else
        {
            System.out.println("Student not found!!");
        }
    }

    @Override
    public Student findStudent(int stuRollno) {
        return hm.get(stuRollno);
    }

}

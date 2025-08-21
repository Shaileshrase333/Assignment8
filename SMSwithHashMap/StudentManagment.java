package Assignment8.SMSwithHashMap;

public interface StudentManagment {

    void addStudent(Student stu);
    void viewStudent();
    void updateStudent(int stuRollno);
    void deleteStudent(int stuRollno);
    Student findStudent(int stuRollno);

}

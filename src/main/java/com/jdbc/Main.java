package main.java.com.jdbc;

public class Main {
    public static void main(String... args) {
        StudentDAO dao = new StudentDAO();
        dao.addStudent("Meghana", "meghana@example.com", 21);
        dao.addStudent("Ravi", "ravi@example.com", 19);
        dao.addStudent("Anjali", "anjali@example.com", 20);
        dao.addStudent("Chethana", "chethana@example.com", 18);

        dao.updateStudentAge(2, 22);
        dao.getAllStudents();
        dao.getStudentById(1);
        dao.deleteStudent(3);
        dao.getAllStudents();
    }
}

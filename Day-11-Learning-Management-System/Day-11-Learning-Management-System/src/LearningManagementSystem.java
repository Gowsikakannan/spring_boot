import java.util.ArrayList;
import java.util.List;

public class LearningManagementSystem {
    private final List<Student> students=new ArrayList<>();
    private final List<Instructor> instructors=new ArrayList<>();
    private final List<Course> courses=new ArrayList<>();
    private final List<Enrollment> enrollments=new ArrayList<>();
    private int nextEnrollmentId=5001;

    public LearningManagementSystem(){
        Instructor i1=new Instructor(101,"Arun Kumar","arun@example.com");
        Instructor i2=new Instructor(102,"Priya Devi","priya@example.com");
        instructors.add(i1); instructors.add(i2);

        Course java=new Course(1,"Java Programming","Java basics and OOP",i1);
        java.addLesson("Introduction to Java");
        java.addLesson("Variables and Data Types");
        java.addLesson("Control Statements");
        java.addLesson("Object-Oriented Programming");

        Course sql=new Course(2,"SQL Fundamentals","Tables, queries, joins and constraints",i2);
        sql.addLesson("Introduction to Databases");
        sql.addLesson("SELECT and WHERE");
        sql.addLesson("Joins");
        sql.addLesson("Constraints");
        courses.add(java); courses.add(sql);
    }

    public Student registerStudent(int id,String name,String email){
        if(id<=0) throw new IllegalArgumentException("Student ID must be positive.");
        if(name==null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");
        if(email==null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("Enter a valid email.");
        for(Student s:students){
            if(s.getId()==id) throw new IllegalArgumentException("Student ID already exists.");
            if(s.getEmail().equalsIgnoreCase(email)) throw new IllegalArgumentException("Email already registered.");
        }
        Student s=new Student(id,name.trim(),email.trim());
        students.add(s);
        return s;
    }
    public List<Course> getCourses(){return courses;}
    public Student findStudent(int id){
        for(Student s:students) if(s.getId()==id) return s;
        return null;
    }
    public Course findCourse(int id){
        for(Course c:courses) if(c.getId()==id) return c;
        return null;
    }
    public Enrollment findEnrollment(int studentId,int courseId){
        for(Enrollment e:enrollments)
            if(e.getStudent().getId()==studentId && e.getCourse().getId()==courseId) return e;
        return null;
    }
    public Enrollment enroll(int studentId,int courseId){
        Student s=findStudent(studentId);
        Course c=findCourse(courseId);
        if(s==null) throw new IllegalArgumentException("Student not found. Register first.");
        if(c==null) throw new IllegalArgumentException("Course not found.");
        if(findEnrollment(studentId,courseId)!=null)
            throw new IllegalArgumentException("Student is already enrolled in this course.");
        Enrollment e=new Enrollment(nextEnrollmentId++,s,c);
        enrollments.add(e); s.enroll(courseId);
        return e;
    }
    public void displayCourses(){
        System.out.println("\n--- Available Courses ---");
        for(Course c:courses)
            System.out.printf("ID: %d | %s | Instructor: %s | Lessons: %d%nDescription: %s%n",
                c.getId(),c.getTitle(),c.getInstructor().getName(),c.getLessons().size(),c.getDescription());
    }
    public void displayProgress(int studentId){
        boolean found=false;
        for(Enrollment e:enrollments) if(e.getStudent().getId()==studentId){
            found=true;
            System.out.printf("%s: %d/%d lessons completed (%.1f%%)%n",
                e.getCourse().getTitle(),e.getCompletedLessons(),
                e.getCourse().getLessons().size(),e.getProgress());
        }
        if(!found) System.out.println("No enrollments found for this student.");
    }
    public void displayStudents(){
        if(students.isEmpty()){System.out.println("No students registered.");return;}
        for(Student s:students)
            System.out.printf("ID: %d | %s | %s%n",s.getId(),s.getName(),s.getEmail());
    }
}

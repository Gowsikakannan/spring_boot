import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student extends User {
    private final List<Integer> enrolledCourseIds = new ArrayList<>();
    public Student(int id, String name, String email){super(id,name,email);}
    public void enroll(int courseId){
        if(!enrolledCourseIds.contains(courseId)) enrolledCourseIds.add(courseId);
    }
    public List<Integer> getEnrolledCourseIds(){
        return Collections.unmodifiableList(enrolledCourseIds);
    }
}

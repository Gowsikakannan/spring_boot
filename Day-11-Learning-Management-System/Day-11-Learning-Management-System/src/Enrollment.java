import java.time.LocalDateTime;

public class Enrollment {
    private final int id;
    private final Student student;
    private final Course course;
    private final LocalDateTime enrolledAt = LocalDateTime.now();
    private int completedLessons=0;
    public Enrollment(int id,Student student,Course course){
        this.id=id; this.student=student; this.course=course;
    }
    public int getId(){return id;}
    public Student getStudent(){return student;}
    public Course getCourse(){return course;}
    public LocalDateTime getEnrolledAt(){return enrolledAt;}
    public int getCompletedLessons(){return completedLessons;}
    public void completeNextLesson(){
        if(completedLessons<course.getLessons().size()) completedLessons++;
    }
    public double getProgress(){
        int total=course.getLessons().size();
        return total==0 ? 0 : completedLessons*100.0/total;
    }
}

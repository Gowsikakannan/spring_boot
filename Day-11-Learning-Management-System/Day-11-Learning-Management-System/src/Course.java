import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Course {
    private final int id;
    private final String title;
    private final String description;
    private final Instructor instructor;
    private final List<String> lessons = new ArrayList<>();
    public Course(int id,String title,String description,Instructor instructor){
        this.id=id; this.title=title; this.description=description; this.instructor=instructor;
    }
    public int getId(){return id;}
    public String getTitle(){return title;}
    public String getDescription(){return description;}
    public Instructor getInstructor(){return instructor;}
    public void addLesson(String lesson){lessons.add(lesson);}
    public List<String> getLessons(){return Collections.unmodifiableList(lessons);}
}

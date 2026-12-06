import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        LearningManagementSystem lms=new LearningManagementSystem();
        while(true){
            System.out.println("\n===== LEARNING MANAGEMENT SYSTEM =====");
            System.out.println("1. Register student");
            System.out.println("2. View courses");
            System.out.println("3. Enroll in a course");
            System.out.println("4. Complete next lesson");
            System.out.println("5. View learning progress");
            System.out.println("6. View registered students");
            System.out.println("7. Exit");
            System.out.print("Choose: ");
            int choice;
            try{choice=Integer.parseInt(sc.nextLine().trim());}
            catch(NumberFormatException ex){System.out.println("Enter a valid menu number.");continue;}
            try{
                switch(choice){
                    case 1:{
                        System.out.print("Student ID: "); int id=Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Name: "); String name=sc.nextLine();
                        System.out.print("Email: "); String email=sc.nextLine();
                        Student s=lms.registerStudent(id,name,email);
                        System.out.println("Registered successfully. Student ID: "+s.getId());
                        break;
                    }
                    case 2: lms.displayCourses(); break;
                    case 3:{
                        System.out.print("Student ID: "); int sid=Integer.parseInt(sc.nextLine().trim());
                        lms.displayCourses();
                        System.out.print("Course ID: "); int cid=Integer.parseInt(sc.nextLine().trim());
                        Enrollment e=lms.enroll(sid,cid);
                        System.out.println("Enrollment successful. Enrollment ID: "+e.getId());
                        break;
                    }
                    case 4:{
                        System.out.print("Student ID: "); int sid=Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Course ID: "); int cid=Integer.parseInt(sc.nextLine().trim());
                        Enrollment e=lms.findEnrollment(sid,cid);
                        if(e==null) System.out.println("Enrollment not found. Enroll first.");
                        else if(e.getCompletedLessons()>=e.getCourse().getLessons().size())
                            System.out.println("All lessons are completed.");
                        else{
                            String lesson=e.getCourse().getLessons().get(e.getCompletedLessons());
                            e.completeNextLesson();
                            System.out.println("Completed: "+lesson);
                            System.out.printf("Progress: %.1f%%%n",e.getProgress());
                        }
                        break;
                    }
                    case 5:{
                        System.out.print("Student ID: ");
                        lms.displayProgress(Integer.parseInt(sc.nextLine().trim()));
                        break;
                    }
                    case 6: lms.displayStudents(); break;
                    case 7: System.out.println("Goodbye!"); sc.close(); return;
                    default: System.out.println("Choose from 1 to 7.");
                }
            }catch(NumberFormatException ex){System.out.println("Please enter a valid number.");}
             catch(IllegalArgumentException ex){System.out.println("Operation failed: "+ex.getMessage());}
        }
    }
}

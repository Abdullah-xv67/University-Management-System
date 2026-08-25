public class Enrollment{
    private Student student;
    private Course course;
    private String semester;
    public Enrollment(){
	this(null,null,null);
    }
    public Enrollment(Student student,Course course,String semester){
        this.student=student;
        this.course=course;
        this.semester=semester;
    }
    public Student getStudent(){
        return student;
    }
    public void setStudent(Student student){
        this.student=student;
    }
    public Course getCourse(){
        return course;
    }
    public void setCourse(Course course){
        this.course=course;
    }
    public String getSemester(){
        return semester;
    }
    public void setSemester(String semester){
        this.semester=semester;
    }
    @Override
    public String toString(){
        return student+" is enrolled in "+course.getCourseTitle()+"("+course.getCourseCode()+") ongoing "+semester+" semester.";
    }
}
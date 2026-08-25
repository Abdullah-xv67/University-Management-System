public class GraduateStudent extends Student implements Calculatable{
private double semesterFee;
private String program;
private String researchTopic;

public GraduateStudent(){
	this(-1,"N/A","N/A",-1,-1,-1,"N/A","N/A");
}
public GraduateStudent(int id,String name,String email,double cgpa,int academicYear,double semesterFee,String program,String researchTopic){
	super(id,name,email,cgpa,academicYear);
	this.semesterFee=semesterFee;
	this.program=program;
	this.researchTopic=researchTopic;
}
public void setSemesterFee(double semesterFee){
	this.semesterFee=semesterFee;
}
public double getSemesterFee(){
	return semesterFee;
}
public void setProgram(String program){
	this.program=program;
}
public String getProgram(){
	return program;
}
public void setResearchTopic(String researchTopic){
	this.researchTopic=researchTopic;
}
public String getResearchTopic(){
	return researchTopic;
}
@Override
public double calculateFee(){
	semesterFee=0;
	for(int i=0;i<getEnrolledCourses().size();i++){
		semesterFee+=this.getEnrolledCourses().get(i).getCourse().getCreditHours()*9985.90;
	}
return semesterFee;
}
@Override
public double calculateCGPA(){
return this.getCGPA();
}
@Override
public String toString(){
	return super.toString()+"\nProgram: "+program+"\nResearch Topic: "+researchTopic+"\nSemester Fee: "+semesterFee;
}
}

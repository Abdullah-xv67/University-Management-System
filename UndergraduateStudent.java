public class UndergraduateStudent extends Student implements Calculatable{
private double semesterFee;
private String program;

public UndergraduateStudent(){
	this(-1,"N/A","N/A",-1,-1,-1,"N/A");
}
public UndergraduateStudent(int id,String name,String email,double cgpa,int academicYear,double semesterFee,String program){
	super(id,name,email,cgpa,academicYear);
	this.semesterFee=semesterFee;
	this.program=program;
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
@Override
public double calculateFee(){
	semesterFee=0;
	for(int i=0;i<getEnrolledCourses().size();i++){
		semesterFee+=this.getEnrolledCourses().get(i).getCourse().getCreditHours()*4536.94;
	}
return semesterFee;
}
@Override
public double calculateCGPA() {
	return this.getCGPA();
}
@Override
public String toString(){
	return super.toString()+"\nProgram: "+program+"\nSemester Fee: "+semesterFee;
}
}

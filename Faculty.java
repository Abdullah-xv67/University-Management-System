import java.util.ArrayList;
public class Faculty extends Person{
private String designation;
private ArrayList<Course> courseAssigned;

public Faculty(){
	this(-1,"N/A","N/A","N/A");
}
public Faculty(int id,String name,String email,String designation){
	super(id,name,email);
	this.designation=designation;
	this.courseAssigned=new ArrayList<Course>();
}
public void setDesignation(String designation){
	this.designation=designation;
}
public String getDesignation(){
	return designation;
}
@Override
public void  setID(int id){
	this.id=id;
}
@Override
public int getID(){
	return id;
}
@Override
public void setName(String name){
	this.name=name;
}
@Override
public String getName(){
	return name;
}
@Override
public void setEmail(String email){
	this.email=email;
}
@Override
public String getEmail(){
	return email;
}
public void assignCourse(Course c){
	courseAssigned.add(c);
	c.setCourseInstructor(this);
}
public String getAssignedCourses(){
	String c="";
	for(int i=0;i<this.courseAssigned.size();i++){
		c+=this.courseAssigned.get(i);
		c+="\n\n";
	}
return c;
}
@Override
public String toString(){
	return super.toString()+"\nDesignation: "+designation+"\nAssigned Courses:\n"+getAssignedCourses() ;
}

}
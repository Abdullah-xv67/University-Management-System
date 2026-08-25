public abstract class Person{
protected  int id;
protected  String name;
protected  String email;
public Person(){
this(-1,"N/A","N/A");
}
public Person(int id,String name,String email){
	this.id=id;
	this.name=name;
	this.email=email;
}
public abstract void  setID(int id);
public abstract int  getID();
public abstract void  setName(String name);
public abstract String getName();
public abstract void setEmail(String email);
public abstract String getEmail();

@Override
public String toString(){
	return "ID: "+id+"\nName: "+name+"\nEmail: "+email;
}

}
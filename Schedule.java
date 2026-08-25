public class Schedule{
private String day;
private String startTime;
private String endTime;
private String room;

public Schedule(){
	this("N/A","N/A","N/A","N/A");
}
public Schedule(String day,String startTime,String endTime,String room){
	this.day=day;
	this.startTime=startTime;
	this.endTime=endTime;
	this.room=room;
}
public void setDay(String day){
	this.day=day;
}
public String getDay(){
	return day;
}
public void setStartTime(String startTime){
	this.startTime=startTime;
}
public String getStartTime(){
	return startTime;
}
public void setEndTime(String endTime){
	this.endTime=endTime;
}
public String getEndTime(){
	return endTime;
}
public void setRoom(String room){
	this.room=room;
}
public String getRoom(){
	return room;
}
@Override
public String toString() {
return "Course Schedule:\nDay: "+day+"\nDuration: "+startTime+"-"+endTime+"\nRoom: "+room;
}
}

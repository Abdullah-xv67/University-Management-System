import java.util.ArrayList;
import java.util.Scanner;
public class Main{
    static Scanner sc=new Scanner(System.in);
    static int choice=0;
    static ArrayList<Department> departments=new ArrayList<Department>();
    static ArrayList<Faculty> facultyList=new ArrayList<Faculty>();
    static ArrayList<Student> studentList=new ArrayList<Student>();
    static ArrayList<Course> courseList=new ArrayList<Course>();

    public static void main(String[] args){
	System.out.println("\n---------------UNIVERSITY MANAGEMENT SYSTEM---------------");
        while(choice!=5){
            System.out.println("1.Faculty Management\n2.Student Management\n3.Department Management\n4.Course Management\n5.Exit\nChoose an option: ");
             choice=sc.nextInt();
	     sc.nextLine();
            switch(choice){
                case 1:
		       choice=0;
		       facultyMenu();
		       choice=0;
			 break;
                case 2: 
		       choice=0;
		       studentMenu();
		       choice=0;
			 break;
                case 3: 
		       choice=0;
		       departmentMenu();
		       choice=0;
			 break;
                case 4:
		       choice=0;
		       courseMenu(); 
		       choice=0;
			break;
		case 5:
   		       System.out.println("Goodbye!");
		       System.exit(0);
                default:
		       choice=0;
		        System.out.println("Invalid option, try again.");
            }
        }
		        System.out.println("Goodbye!");
		        System.exit(0);
        
    }
//-------------------------------------------Faculty-----------------------------------------------

    static void facultyMenu(){
            System.out.println("\n----------Faculty Management----------");
        while(choice!=4){
            System.out.println("1. Add Faculty\n2. View All Faculty\n3. Assign Course to Faculty\n4. Back\nChoose an option: ");
		choice=sc.nextInt();
                sc.nextLine();
            switch(choice){
                case 1: 
		        choice=0;
			addFaculty(); 
		        choice=0;
			break;
                case 2:
		        choice=0;
		        viewAllFacultyMembers();
		        choice=0;
		        break;
                case 3: 
		        choice=0;
		        assignCourseToFaculty();
		        choice=0;
		        break;
		case 4:
			choice=4;
			break;
                default: 
		        choice=0;
		        System.out.println("Invalid option, try again.");
            }
        }
    }
    static void addFaculty(){
        System.out.print("Enter ID:");
        int id =sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name:");
        String name =sc.nextLine();
        System.out.print("Enter Email:");
        String email =sc.nextLine();
        System.out.print("Enter Designation:");
        String designation =sc.nextLine();

        Faculty f =new Faculty(id,name,email,designation);
        facultyList.add(f);
        System.out.println("Faculty member added successfully!");
    }

    static void viewAllFacultyMembers(){
        if(facultyList.isEmpty()){
            System.out.println("No faculty members has been found.");
            return;
        }
        for(int i=0;i<facultyList.size();i++){
            System.out.println(facultyList.get(i));
            System.out.println("--------------------------------");
        }
    }

    static void assignCourseToFaculty(){
	Faculty f=findFacultyById();
        if(f==null) 
	return;
	Course c=findCourseByCode();
        if(c==null) 
	return;
        f.assignCourse(c);
        System.out.println("Course assigned to faculty successfully!");
    }

//---------------------------------------Student-------------------------------------------
    static void studentMenu(){
            System.out.println("\n--- Student Management ---");
        while(choice!=7){
            System.out.println("1. Add Undergraduate Student\n2. Add Graduate Student\n3. View All Students\n4. Enroll Student in Course\n5. Calculate Fee\n6. Calculate CGPA\n7. Back\nChoose an option: ");
 	    choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1: 
			choice=0;
			addUndergraduateStudent(); 
			choice=0;
			break;
                case 2: 
			choice=0;
			addGraduateStudent(); 
			choice=0;
			break;
                case 3: 
			choice=0;
			viewAllStudents(); 
			choice=0;
			break;
                case 4: 
			choice=0;
			enrollStudentInCourse(); 
			choice=0;
			break;
                case 5: 
			choice=0;
			calculateFee(); 
			choice=0;
			break;
                case 6: 
			choice=0;
			calculateCgpaMenu(); 
			choice=0;
			break;
		case 7:
			choice=7;
			break;
                default:
			choice=0;
			System.out.println("Invalid option, try again.");
			choice=0;
            }
        }
    }

    static void addUndergraduateStudent(){
        System.out.print("Enter ID:");
        int id =sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name:");
        String name =sc.nextLine();
        System.out.print("Enter Email:");
        String email =sc.nextLine();
        System.out.print("Enter CGPA:");
        double cgpa =sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Academic Year: ");
        int year =sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Semester Fee: ");
        double fee =sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Program: ");
        String program =sc.nextLine();

        UndergraduateStudent s=new UndergraduateStudent(id,name,email,cgpa,year,fee,program);
        studentList.add(s);
        System.out.println("Undergraduate student added successfully!");
    }

    static void addGraduateStudent(){
        System.out.print("Enter ID: ");
        int id =sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name =sc.nextLine();
        System.out.print("Enter Email: ");
        String email =sc.nextLine();
        System.out.print("Enter CGPA: ");
        double cgpa =sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Academic Year: ");
        int year =sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Semester Fee: ");
        double fee =sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Program: ");
        String program =sc.nextLine();
        System.out.print("Enter Research Topic: ");
        String topic =sc.nextLine();

        GraduateStudent s=new GraduateStudent(id,name,email,cgpa,year,fee,program,topic);
        studentList.add(s);
        System.out.println("Graduate student added successfully!");
    }

    static void viewAllStudents(){
        if(studentList.isEmpty()){
            System.out.println("No students has been found.");
            return;
        }
        for(int i=0;i<studentList.size();i++){
            System.out.println(studentList.get(i));
            System.out.println("------------------------");
        }
    }

    static void enrollStudentInCourse(){
	Student s=findStudentById();
        if(s==null)
	return;
	Course c=findCourseByCode();
        if(c==null)
	return;
        System.out.print("Enter Semester(e.g. Fall 2026):");
        String semester =sc.nextLine();
        s.enrollCourse(c,semester);
        System.out.println("Student enrolled successfully!");
    }

    static void calculateFee(){
   	Student s=findStudentById();
    	if(s==null) 
	return;
    	double fee=0;
    	if(s instanceof UndergraduateStudent) 
		fee =((UndergraduateStudent)s).calculateFee();
    	else if(s instanceof GraduateStudent) 
		fee =((GraduateStudent)s).calculateFee();
    	else{
		System.out.println("Error!"); 
		return; 
	}
    	System.out.println("Calculated Semester Fee: "+fee);
	}

    static void calculateCgpaMenu(){
   	 Student s=findStudentById();
   	 if(s==null) 
		return;
   	 if(s instanceof UndergraduateStudent) 
		System.out.println("CGPA: "+((UndergraduateStudent)s).calculateCGPA());
  	 else if(s instanceof GraduateStudent) 
		System.out.println("CGPA: "+((GraduateStudent)s).calculateCGPA());
   	 else 
		System.out.println("CGPA: "+s.getCGPA());
	}	

//------------------------------------------Department------------------------------------
    static void departmentMenu(){
        while(choice!=6){
            System.out.println("\n--- Department Management ---");
            System.out.println("1. Add Department\n2. View All Departments\n3. Add Faculty to Department\n4. Add Course to Department\n5. Add Student to Department\n6. Back\nChoose an option: ");
	    choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1: 
			choice=0;
			addDepartment(); 
			choice=0;
			break;
                case 2:
			choice=0;
			viewAllDepartments(); 
			choice=0;
			break;
                case 3: 
			choice=0;
			addFacultyToDepartment(); 
			choice=0;
			break;
                case 4: 
			choice=0;
			addCourseToDepartment(); 
			choice=0;
			break;
                case 5: 
			choice=0;
			addStudentToDepartment(); 
			choice=0;
			break;
		case 6:
			choice=6;
			break;
                default: 
			choice=0;
			System.out.println("Invalid option, try again.");
			choice=0;
            }
        }
    }

    static void addDepartment(){
        System.out.print("Enter Department ID:");
        int id =sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Department Name:");
        String name =sc.nextLine();
        Department d=new Department(id,name);
        departments.add(d);
        System.out.println("Department added successfully!");
    }

    static void viewAllDepartments(){
        if(departments.isEmpty()){
            System.out.println("No departments has been found.");
            return;
        }
        for(int i=0;i<departments.size();i++){
            System.out.println(departments.get(i));
            System.out.println("------------------------");
        }
    }

    static void addFacultyToDepartment(){
        Department d=findDepartmentById();
        if(d==null) 
	return;
        Faculty f=findFacultyById();
        if(f==null) 	
	return;
        d.addFaculty(f);
        System.out.println("Faculty added to department successfully!");
    }

    static void addCourseToDepartment(){
        Department d=findDepartmentById();
        if(d==null) 
	return;
        Course c=findCourseByCode();
        if(c==null) 
	return;
        d.addCourse(c);
        System.out.println("Course added to department successfully!");
    }

    static void addStudentToDepartment(){
        Department d=findDepartmentById();
        if(d==null) 
	return;
        Student s=findStudentById();
        if(s==null) 
	return;
        d.addStudent(s);
        System.out.println("Student added to department successfully!");
    }

//---------------------------------------Course-----------------------------------------------
    static void courseMenu(){
    
        while(choice!=5){
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course\n2. View All Courses\n3. Set Course Schedule\n4. View Enrolled Students in a Course\n5. Back\nChoose an option: ");
	    choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1: 
			choice=0;
			addCourse(); 
			choice=0;
			break;
                case 2: 
			choice=0;
			viewAllCourses(); 
			choice=0;
			break;
                case 3: 
			choice=0;
			setCourseSchedule(); 
			choice=0;
			break;
                case 4: 
			choice=0;
			viewEnrolledStudents(); 
			choice=0;
			break;
		case 5:
			choice=5;
			break;
                default: 
			choice=0;
			System.out.println("Invalid option, try again.");
			choice=0;
            }
        }
    }

    static void addCourse(){
        System.out.print("Enter Course Code: ");
        String code =sc.nextLine();
        System.out.print("Enter Course Title: ");
        String title =sc.nextLine();
        System.out.print("Enter Credit Hours: ");
        int hours =sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Course Capacity: ");
        int capacity =sc.nextInt();
        sc.nextLine();

        Course c =new Course(code,title,hours,capacity);
        courseList.add(c);
        System.out.println("Course added successfully!");
    }

    static void viewAllCourses(){
        if(courseList.isEmpty()){
            System.out.println("No courses has been found.");
            return;
        }
        for(int i=0;i<courseList.size();i++){
            System.out.println(courseList.get(i));
            System.out.println("------------------------");
        }
    }

    static void setCourseSchedule(){
        Course c=findCourseByCode();
        if(c==null) 
	return;
        System.out.print("Enter Day: ");
        String day =sc.nextLine();
        System.out.print("Enter Start Time: ");
        String start =sc.nextLine();
        System.out.print("Enter End Time: ");
        String end =sc.nextLine();
        System.out.print("Enter Room: ");
        String room =sc.nextLine();

        c.setSchedule(new Schedule(day, start, end, room));
        System.out.println("Schedule set successfully!");
    }

    static void viewEnrolledStudents(){
        Course c=findCourseByCode();
        if(c==null) 
	return;
        System.out.println(c.getEnrolledStudents());
    }

//------------------------------------------------additional----------------------------------------
    static Student findStudentById(){
        System.out.print("Enter Student ID:");
        int id =sc.nextInt();
        sc.nextLine();
        for(int i=0;i<studentList.size();i++){
            if (studentList.get(i).getID()==id)
		 return studentList.get(i);
        }
        System.out.println("Student not found.");
        return null;
    }

    static Course findCourseByCode(){
        System.out.print("Enter Course Code: ");
        String code =sc.nextLine();
        for(int i=0;i<courseList.size();i++){
            if (courseList.get(i).getCourseCode().equalsIgnoreCase(code))
		return courseList.get(i);
        }
        System.out.println("Course not found.");
        return null;
    }

    static Department findDepartmentById(){
        System.out.print("Enter Department ID:");
        int id=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<departments.size();i++){
            if(departments.get(i).getDeptID()==id) 
		return departments.get(i);
        }
        System.out.println("Department not found.");
        return null;
    }
    static Faculty findFacultyById(){
        System.out.print("Enter Faculty ID:");
        int id=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<facultyList.size();i++){
            if(facultyList.get(i).getID()==id) 
		return facultyList.get(i);
        }
        System.out.println("Faculty not found.");
        return null;
    }
}
 
package Forme;
public class Student {
	
	private String studentName;
	private int studentID;
	private int studentYear;
	
	public Student(String name, int id, int year) {
		this.studentName = name;
		this.studentID = id;
		this.studentYear = year;
	}
	
	public void aboutstudent() {
		System.out.println("Name: " + studentName);
		System.out.println("ID:" + studentID);
		System.out.println("Year of study: " + studentYear);
	}
	public void idIncrease() {
		studentID+=1;
		studentYear+=1;
	}
	
	public static void main(String[] args) {
		Student bala = new Student("Alibek", 2, 2023);
		
		bala.aboutstudent();
		bala.idIncrease();
		bala.aboutstudent();		
	}

}
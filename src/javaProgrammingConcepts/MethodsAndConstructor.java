package javaProgrammingConcepts;

public class MethodsAndConstructor {

	int id;
	String name;
	int salary;
	char grade;
	
	public MethodsAndConstructor(int sid, String sname, int sal, char gr) {
		id = sid;
		name = sname;
		salary = sal;
		grade = gr;
	}
	
	public void printStudentData() {
		System.out.println(id+"  "+name+"  "+salary+"  "+grade);
	}
}

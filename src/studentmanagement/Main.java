package studentmanagement;

public class Main {
	
	public static void main(String[] args) {
		Student s1 =new Student("Muskan",19);
		
		System.out.println("Name: "+s1.getName());
		System.out.println("Age: "+s1.getAge());
		s1.setName("Muskan");
		s1.setAge(19);
		
	}

}

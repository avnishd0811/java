class Student {
	String firstname;
	String lastname;
	int age;
    public Student() {
    System.out.println("executed");
    return;
    }
    public Student(int marks,int subjects){
    	System.out.println(subjects);
    	System.out.println(marks);
    }

    public static void main(String args[]) {
        Student obj = new Student();
        Student obj1=new Student(88,5);
    }
}

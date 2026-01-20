 public class car{
 	String model;
 	String color;
 	int horsepower;
 public	void start(){
 	System.out.println("Car Started");

 	}
 	 public void Stop(){
 	System.out.println("Car Stopped");
 	}
 	public int add( int num1,int num2){
 		int result=num1+num2;
 		return result;
 	}
 	 public static void main(String[] args) {
 	 	car c=new car();
 		c.start();
 		c.Stop();
 		int sum=c.add(5,6);
 		System.out.println(sum);

 	}
 }
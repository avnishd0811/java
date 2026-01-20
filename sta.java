 class sta{
   String carname="creta";
   static int noofcar=4;// static number declare
   static  int engine;
   static 
   {
    engine=1;
    System.out.println("static executed");
   }
  /* public static int show(int num1,int num2){
   	 int result=num1+num2;
   	 return result;
   }*/

   public static void main (String args[]){
   	sta s=new sta();
   //	int sum = show(10,20);
   //	System.out.println(sum);
   System.out.println(sta.engine);
   }
 }
class stringmethods{
	public static void main (String args[]){
	String comp="hey";
	String com="Hello";
	boolean b1=comp.equals(com);
	System.out.println(b1);
	String c="Avnish";
	System.out.println(c.charAt(3));
	String con="Avnish";
	String ca="Deshpande";
	System.out.println(con+""+ca);
	String a="AvnishD";
	System.out.println(a.length());
	String b="avnish";
	System.out.println(b.toUpperCase());
	String low="AVNISH";
	System.out.println(low.toLowerCase());
	int age=30;
	String message="age is"+age;
	System.out.println(message);
	String t="AvnishD";
	System.out.println(t.indexOf("A"));
	String v = "AvnishD";
    System.out.println(v.trim());
    StringBuffer sb = new StringBuffer();
    sb.append("Avi");
    System.out.println(sb);
    String m="AvnishD";
    System.out.println(m.substring(0,4));
    String aage = "18";
	int myAge = Integer.parseInt(aage);
	System.out.println(myAge);
	String s="AvnishD";
	System.out.println(s.replace("D","Deshapnde"));

	}
}
package MethodHiding;

public class Child extends Parent{
	
	public static void m1()
	{
		System.out.println("Calling m1 from child");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent p = new Parent();
		p.m1();
		//Hello world
		Parent p2 = new Child();
		p2.m1();
		//Hello world
		
		//you know both calls gives same output 
		//overriding static methods depends on the reference type not the child type
		
		//Parent is the reference type here in both case hence parent method only gets called`bb  

	}

}

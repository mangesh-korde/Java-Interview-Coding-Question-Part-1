package com.mangesh;

public class Student {

	int id;
	String name;
	double per;
	
	public Student(int id,String name,double per)
	{
		this.id=id;
		this.name=name;
		this.per=per;
	}
	
	public Student(Student stud)
	{
		this.id=stud.id;
		this.name=stud.name;
		this.per=stud.per;
	}
	
	public void show()
	{
		System.out.println("-----------------------------");
		System.out.println(id);
		System.out.println(name);
		System.out.println(per);
	}
	
	public static void main(String[] args) {
		
		Student s1=new Student(1,"Aman",67.89);
		s1.show();
		
		Student s2=new Student(s1);
		s2.show();
	}
}

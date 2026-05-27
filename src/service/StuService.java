package service;

import java.util.ArrayList;
import java.util.Scanner;
import model.Student;
public class StuService {
	
	ArrayList<Student> list = new ArrayList<>();
	
	Scanner sc=new Scanner(System.in);
	
	//create 
	public void AddStudent() {
		System.out.println("Enter ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Name: ");
		String name = sc.nextLine();
		
		System.out.println("Age: ");
		int a = sc.nextInt();
		
		Student st = new Student(id, name, a);
		list.add(st);
		System.out.println("Student added Successfully");
	}
	
	//Read
	public void ViewStudent() {
		if(list.isEmpty()) {
			System.out.println("No Student Found");
			return;
		}
		for(Student st:list) {
			st.display();
		}
	}
	
	//Update
	public void UpdateStudent() {
		System.out.println("Enter Student ID:");
		int id = sc.nextInt();
		boolean fn = false;
		
		for(Student st:list) {
			if(st.getId() == id) {
				sc.nextLine();
				System.out.println("Enter the new Name: ");
				String name=sc.nextLine();
				
				System.out.println("Enter the new Age: ");
				int a = sc.nextInt();
				
				st.setName(name);
				st.setAge(a);
				
				System.out.println("Student updated Successfully");
				fn = true;
			}
		}
		if(!fn) {
			System.out.println("Student not Found");
		}
	}
	
	//Delete
	public void DeleteStudent() {
		System.out.println("Enter Student ID to delete: ");
		int id = sc.nextInt();
		
		boolean fn = false;
		
		for(Student st:list) {
			if(st.getId() == id) {
				list.remove(st);
				
				System.out.println("Student Deleted Successfully");
				 fn = true;
				 break;
			}
		}
		if(!fn) {
			System.out.println("Student Not Found");
		}
	}
	

}

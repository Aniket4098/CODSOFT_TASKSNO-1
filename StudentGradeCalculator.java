package Task_2;
import java.util.*;

public class StudentGradeCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Entere a Student Name: ");
		String name=sc.nextLine();
		System.out.println();
		System.out.println("Enter Marathi Marks:");
		int marathi=sc.nextInt();
		System.out.println("Enter Physics Marks:");
		int physics=sc.nextInt();
		System.out.println("Enter Chemistry Marks:");
		int Chemistry=sc.nextInt();
		System.out.println("Enter Biology Marks:");
		int Bio=sc.nextInt();
		System.out.println("Enter Maths Marks:");
		int math=sc.nextInt();
		System.out.println();
		System.out.println("---------Student Result-----------");
		System.out.println();
		int total=marathi+physics+Chemistry+Bio+math;
		
		Double Average_Percentage=total/5.0;
		
		String Grade;
		String Result;
		
		if(Average_Percentage>=90)
		{
		   Grade="A+";
		   Result="Pass";
		  
		}
		else if(Average_Percentage>=80) 
		{
			
			Grade="A";
			Result="Pass";
			  
			
		}
		else if(Average_Percentage>=70)
		{
			Grade="B";
			Result="Pass";
			  
		}
		else if(Average_Percentage>=60) {
			Grade="C";
			Result="Pass";
			  
		}
		else if(Average_Percentage>=40){
			Grade="D";
			Result="Pass";
			  
		}
		else
		{
			Grade="Fail";
			Result="Fail";
			  
		}
		
		System.out.println("Student Name: "+name);
		System.out.println("Total Marks: "+total+"/500");
		System.out.println("Percentage: "+Average_Percentage);
		System.out.println("Grade: "+Grade);
		System.out.println();
		System.out.println("Result: "+Result);
		
	
	}

}

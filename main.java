package week1;

public class main{
    public static void main(String[] args) {
        reslutCalculator sc = new reslutCalculator("Sunny", "219E1A05B5",new int[]{90,55,77,88});
        sc.displayDetail();
        sc.calculate(0, 0);
        sc.calculate(75);
        
    }
}
abstract class Person{
String name;
String rollNo;
public Person(String name, String rollNo){
    this.name=name;
    this.rollNo = rollNo;
}
public abstract void displayDetail();

}
class Student extends Person{
    private int[] marks;

    public Student(String name, String rollNo,int[] marks) {
        super(name,rollNo);
        this.marks = marks;
    }
public void calculate( float total,  float avg){
    total=0;
     avg =0;
    for(int i =0; i<marks.length;i++){
        total += marks[i];
        avg=total/marks.length;
    }
    System.out.println("Total marks: "+total);
    System.out.println("Average Marks: "+avg);
}
public void displayDetail(){
    System.out.println("Student Information");
    System.out.println("Name: "+name);
    System.out.println("Roll Number: "+rollNo);
} 
}
class reslutCalculator extends Student{
    public reslutCalculator(String name, String rollNo,int[] marks) {
        super(name,rollNo,marks);
   
    }
    public void calculate(float avg){
      if(avg>=35){
        System.out.println("RESULT: PASS");

      } else {
        System.out.println("RESULT: FAIL");
      }
    }
    public void displayDetail(){
    System.out.println("Student Information");
    System.out.println("Name: "+name);
    System.out.println("Roll Number: "+rollNo);
} 


}


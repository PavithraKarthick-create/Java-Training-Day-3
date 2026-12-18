class Employee
{
    int id;
    String name;
    double salary;
    int age;

void display()
    {
        System.out.println("ID:"+id);
        System.out.println("Name:"+name);
        System.out.println("Salary:"+salary);
        System.out.println("Age:"+age);
    }
}
class Sales extends Employee
{

}
class Marketing extends Employee
{

}
public class Inheritance 
{
 public static void main(String[] args) 
 {
    Sales s1=new Sales();
    s1.id=101;
    s1.name="Pavithra";
    s1.salary=10000;
    s1.age=21;
    s1.display();
    Marketing s2=new Marketing();                
    s2.id=102;
    s2.name="Karthick";
    s2.salary=10000;
    s2.age=25;
    s2.display();
 }   
}

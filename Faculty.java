// using this keyword to addres the objetc pof a class 
// employee(int id,String name)
// {
//     this.id=id; this is reduce the name condlict like local and gloabal variables have the same name but the comilar gets confused during the compilation
//    this.name=name;
class Student
{
 int id;
 String name;
 char grade;   
Student(int i,String j,char s)
{
    id=i;
    name=j;
    grade=s;
}
public void Display()
{
System.out.println("Id:"+id);
System.out.println("Name:"+name);
System.out.println("Grade:"+grade);
}
}
public class Faculty
{
public static void main(String[] args) 
{
    Student t= new Student(101,"Pavithra",'S');
    t.Display();    
}
}

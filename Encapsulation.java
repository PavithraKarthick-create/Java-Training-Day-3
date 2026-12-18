class User
{
    private String name;
    private String password;
public void setname(String name)
{
    this.name=name;
}
public String getname()
{
    return name;
}
public void setpassword(String password)
{
    this.password=password;
}
public String getpassword()
{
    return password;
}
}
public class Encapsulation
{
 public static void main(String[] args)
 {
    User t=new User();
    t.setname("Pavithra");
    t.setpassword("Pavi@123");
    System.out.println(t.getname()+"\n"+t.getpassword());
    
 }   

}

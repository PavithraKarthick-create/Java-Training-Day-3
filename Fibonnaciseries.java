public class Fibonnaciseries
{
 public static void main(String args[])
 {
    int a =0;
    int n=5;
    int b=1;
    for(int i=0;i<=n;i++)
    {
        System.out.print(a);
        int next=a+b;
        a=b;
        b=next;
    }
 }   
}

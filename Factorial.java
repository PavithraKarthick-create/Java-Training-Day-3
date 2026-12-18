public class Factorial
{
static int Fibo(int n)
{
    if(n==0 || n==1)
    {
        return n;
    }
    return Fibo(n-1)+Fibo(n-2);
}
public static void main(String[] args)
{
int n=10;
for(int i=0;i<=n;i++) 
{
System.out.print(Fibo(i));
}    
}
}
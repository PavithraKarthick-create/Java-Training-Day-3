public class EvenNumber
{
static int Even(int n)
{
    if(n%2==0)
    {
        return n;
    }
    return 0;
}
public static void main(String[] args) 
{
int c=0;
int n=10;
int d=0;
for(int i=2;i<=n;i++)
    {
        if(Even(i)!=0)
        {
        System.out.print(Even(i));
        c=c+1;
        d+=Even(i);
        }
    }  
System.out.println("\nCounts in that:"+c);
System.out.println("Counts in that:"+d);
}
}

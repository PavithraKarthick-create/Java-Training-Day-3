// 1
// 2
// 3
// 4
// 5
// 6
// 7
// 8
// 9
// 10
class Recursive 
{
static int come(int n)
{
    if (n==0)
    {
        return n;
    }
    int b=come(n-1);
    System.out.println(n);
    return b;
}
public static void main(String[] args) 
{
System.out.println("Return value:"+come(10));
}
}

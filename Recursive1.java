class Recursive1
{
static int fall(int n)
{
    if (n==0)
    {
        return n;
    }
    System.out.println(n);
    int f = fall(n-1);
    return f;
}
public static void main(String[] args)
{
fall(10);
}
}
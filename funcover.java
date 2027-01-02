public class funcover{
    public static int sum(int a, int b)
    {
        return a+b;

    }
    public static int sum(int a, int b , int c)
    {
        return a+b+c;
    }
    public static float sum(float a, float b)
    {
        return a+b;
    }
    void main()
    {
        IO.println(sum(5,2));
        IO.println(sum(5,2,1));
        IO.println(sum(3.2f,2.1f));
    }
}
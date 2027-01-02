public class charpattern{
    void main()
    {
        int n = 4;
        char ch='A';
        for(int j=1; j<=n ; j++)
        {
            for(int i=1; i<=j ; i++)
            {
                IO.print(ch);
                ch++;
            }
            IO.print("\n");
        }
    }
}
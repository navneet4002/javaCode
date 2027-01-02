public class inverted{
    void main()
    {
        for(int j=1 ; j<=4; j++)
        {
            for(int i=4 ; i>=j ; i--)
            {
                IO.print("*");
            }
            IO.print("\n");
        }
    }
}
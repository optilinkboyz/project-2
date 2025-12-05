public class Dominostein
{
    private int[] p;

    public Dominostein(int[] p)
    {
        this.p = p;
    }
    
    public Dominostein(int p1, int p2)
    {
        this.p = new int[]{p1,p2};
    }

    public int[] getPunkte()
    {
        return this.p;
    }
}

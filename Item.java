public class Item
{
    private int price;
    private String name;

    public Item(int p, String n)
    {
        this.price = p;
        this.name = n;
    }

    public int getPrice()
    {
        return this.price;
    }
    
    public String getName()
    {
        return this.name;
    }
}
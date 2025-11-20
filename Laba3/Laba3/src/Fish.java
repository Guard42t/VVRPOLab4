public class Fish 
{
    public enum FishType
    {
        PREDATOR, 
        PEACEFUL
    }

    private int weight;
    private FishType type;
    private FishSize size;

    public Fish(FishType type, int weight, int height, int width)
    {
        this.type = type;
        this.weight = weight;
        this.size = new FishSize(width, height);
    }

    public int GetWeight()
    {
        return this.weight;
    }

    public int GetHeight()
    {
        return size.GetHeight();
    }

    public FishType GetType()
    {
        return this.type;
    }

    public String GetFishInfo()
    {
        return "Ordinary fish. Type: " + this.GetType().toString() + ". Weight = " + this.GetWeight() + " Length = " + this.GetHeight();
    }
}

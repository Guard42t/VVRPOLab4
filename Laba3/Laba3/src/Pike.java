public class Pike extends Fish
{
    public Pike(FishType type, int weight, int height, int width) 
    {
        super(type, weight, height, width);
    }

    @Override
    public String GetFishInfo()
    {
        return "Pike. Type: " + this.GetType().toString() + ". Weight = " + this.GetWeight() + " Length = " + this.GetHeight();
    }
}

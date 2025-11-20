public class Bleak extends Fish
{
    public Bleak(FishType type, int weight, int height, int width) 
    {
        super(type, weight, height, width);
    }

    @Override
    public String GetFishInfo()
    {
        return "Bleak. Type: " + this.GetType().toString() + ". Weight = " + this.GetWeight() + " Length = " + this.GetHeight();
    }
}

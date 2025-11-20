public class Asp extends Fish
{
    public Asp(FishType type, int weight, int height, int width) 
    {
        super(type, weight, height, width);
    }

    @Override
    public String GetFishInfo()
    {
        return "Asp. Type: " + this.GetType().toString() + ". Weight = " + this.GetWeight() + " Length = " + this.GetHeight();
    }
}

public class Roach extends Fish
{
    public Roach(FishType type, int weight, int height, int width) 
    {
        super(type, weight, height, width);
    }

    @Override
    public String GetFishInfo()
    {
        return "Roach. Type: " + this.GetType().toString() + ". Weight = " + this.GetWeight() + " Length = " + this.GetHeight();
    }
}

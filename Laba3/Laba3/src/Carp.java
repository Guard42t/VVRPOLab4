public class Carp extends Fish
{
    public Carp(FishType type, int weight, int height, int width) 
    {
        super(type, weight, height, width);
    }

    @Override
    public String GetFishInfo()
    {
        return "Carp. Type: " + this.GetType().toString() + ". Weight = " + this.GetWeight() + " Length = " + this.GetHeight();
    }
}

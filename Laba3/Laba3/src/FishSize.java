public class FishSize
{
    private int height;
    private int width;
    
    public FishSize(int width, int height)
    {
        this.width = width;
        this.height = height;
    }

    public String SizeInfo()
    {
        return "Width = " + this.width + ", height = " + this.height;
    }

    public int GetHeight()
    {
        return this.height;
    }

    public int GetWidth()
    {
        return this.width;
    }
}

import java.util.Scanner;

public class App 
{
    public static Fish.FishType Predator = Fish.FishType.PREDATOR;
    public static Fish.FishType Peaceful = Fish.FishType.PEACEFUL;
    private static Fish[] fishBox = new Fish[10];
    public static Scanner scanner = new Scanner(System.in);

    private static void PrintFish(Fish fish)
    {
        System.out.printf("%s\n", fish.GetFishInfo());
    }

    private static void PrintFullListWithFish()
    {
        if(fishBox[0] == null)
            System.out.printf("Firstly create the fish\n");
        else
        {
            for(int i = 0; i < fishBox.length; i++)
                PrintFish(fishBox[i]);
        }
    }

    private static int randomInt()
    {
        return (int)Math.round(Math.random() * 400);
    }

    private static void CreateNewRandomFish()
    {
        fishBox[0] = new Asp(Predator, randomInt(), randomInt(), randomInt());
        fishBox[1] = new Asp(Peaceful, randomInt(), randomInt(), randomInt());
        fishBox[2] = new Bleak(Predator, randomInt(), randomInt(), randomInt());
        fishBox[3] = new Bleak(Peaceful, randomInt(), randomInt(), randomInt());
        fishBox[4] = new Carp(Predator, randomInt(), randomInt(), randomInt());
        fishBox[5] = new Carp(Peaceful, randomInt(), randomInt(), randomInt());
        fishBox[6] = new Pike(Predator, randomInt(), randomInt(), randomInt());
        fishBox[7] = new Pike(Peaceful, randomInt(), randomInt(), randomInt());
        fishBox[8] = new Roach(Predator, randomInt(), randomInt(), randomInt());
        fishBox[9] = new Roach(Peaceful, randomInt(), randomInt(), randomInt());
    }

    private static void PrintPredatorsWithBigWeight()
    {
        if(fishBox[0] == null)
            System.out.printf("Firstly create the fish\n");
        else
        {
            for(int i = 0; i < fishBox.length; i++)
            {
                if(fishBox[i].GetType() == Predator && fishBox[i].GetWeight() > 200)
                    PrintFish(fishBox[i]);
            }
        }
    }

    private static void PrintLongestFish()
    {
        if(fishBox[0] == null)
            System.out.printf("Firstly create the fish\n");
        else
        {   
            int greatLength = fishBox[0].GetHeight();
            int greatIndex = 0;

            for(int i = 1; i < fishBox.length; i++)
            {
                if(greatLength < fishBox[i].GetHeight())
                {
                    greatLength = fishBox[i].GetHeight();
                    greatIndex = i;
                }   
            }

            PrintFish(fishBox[greatIndex]);
        }
    }

    public static void main(String[] args)
    {
        int choose = 1;
        while(choose != 0)
        {
            System.out.printf("=============================\n");
            System.out.printf("1 - Create new 10 random fish\n");
            System.out.printf("2 - Print full list with fish\n");
            System.out.printf("3 - Print predators with weight > 200\n");
            System.out.printf("4 - Print the longest fish\n");
            System.out.printf("0 - Exit\n");
            System.out.printf("=============================\n");
        
            choose = scanner.nextInt();

            switch(choose)
            {
                case 0: choose = 0;
                    scanner.close();
                    break;
                
                case 1: CreateNewRandomFish();
                    break;

                case 2: PrintFullListWithFish();
                    break;

                case 3: PrintPredatorsWithBigWeight();
                    break;
                
                case 4: PrintLongestFish();
                    break;

                default: System.out.printf("Incorrect input!\n");
                    break;
            }
        }


    }
}

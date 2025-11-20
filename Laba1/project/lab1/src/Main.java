import java.util.Arrays;
import java.util.Scanner;

public class Main 
{
    private static Scanner scanner = new Scanner(System.in);

    public static int inputInt()
    {
        int input = 0;

        System.out.printf("Input integer number: ");
        input = scanner.nextInt();

        return input;
    }

    public static int getApplicantsWithGoodMarksCount(Applicant[] applicants, int length)
    {
        int count = 0;
        for(int i = 0; i < length; i++)
        {
            if(!applicants[i].isSatisfactory())
            {
                count++;
            }
        }

        return count;
    }

    public static void printApplicantsWithUnsatisfactoryRating(Applicant[] applicants)
    {
        int length = applicants.length;
        int j = 0;

        String[] applicantsWithSatisfactoryRating = new String[getApplicantsWithGoodMarksCount(applicants, length)];

        for(int i = 0; i < length; i++)
        {
            if(!applicants[i].isSatisfactory())
            {
                applicantsWithSatisfactoryRating[j] = applicants[i].getSurname();
                j++;
            }
        }

        System.out.printf("Applicants with satisfactory rating: %s\n", Arrays.toString(applicantsWithSatisfactoryRating));
    }


    public static float inputAvgRating()
    {
        float avgRating = 0.0f;

        System.out.printf("Input average rating: ");
        avgRating = scanner.nextFloat();

        return avgRating;
    }

    public static int getCountApplicantsWithAvgRatingHigher(Applicant[] applicants, int length, float avgRating)
    {
        int count = 0;

        for(int i = 0; i < length; i++)
        {
            if(applicants[i].getAverageRating() > avgRating)
                count++;
        }

        return count;
    }

    public static void getApplicantsWithAvgRatingHigher(Applicant[] applicants)
    {
        int length = applicants.length;
        int j = 0;
        float avgRating = inputAvgRating();

        String[] ApplicantsWithAvgRatingHigher = new String[getCountApplicantsWithAvgRatingHigher(applicants, length, avgRating)];

        for(int i = 0; i < length; i++)
        {
            if(applicants[i].getAverageRating() > avgRating)
            {
                ApplicantsWithAvgRatingHigher[j] = applicants[i].getSurname();
                j++;
            }
        }

        System.out.printf("Applicants with avg rating higher than %.1f: %s\n",avgRating, Arrays.toString(ApplicantsWithAvgRatingHigher));
    }

    public static int inputQuantity()
    {
        int quantity = 0;

        System.out.printf("Input quantity of best applicants: ");
        quantity = scanner.nextInt();

        return quantity;
    }

    public static Applicant[] sortApplicantsWithAvgRating(Applicant[] applicants)
    {
        for(int i = 0; i < applicants.length - 1; i++)
        {
            for(int j = i + 1; j < applicants.length; j++)
            {
                if(applicants[i].getAverageRating() < applicants[j].getAverageRating())
                {
                    Applicant buf = applicants[i];
                    applicants[i] = applicants[j];
                    applicants[j] = buf;
                }
            }
        }

        return applicants;
    }

    public static void getBestApplicants(Applicant[] applicants)
    {
        int length = applicants.length;
        int quantity = inputQuantity();

        if(quantity > length)
        {
            System.out.printf("Incorrect input! There is to many!\n");
        }
        else
        {
            applicants = sortApplicantsWithAvgRating(applicants);

            for(int i = 0; i < quantity; i++)
                System.out.printf("Applicant %s with average rating %.1f\n", applicants[i].getSurname(), applicants[i].getAverageRating());
        }
    }

    public static void main(String[] args) 
    {
        int[] rating1 = {6, 7, 2, 6, 9};
        int[] rating2 = {8, 9, 9, 10, 6, 7};
        int[] rating3 = {2, 3, 5};
        int[] rating4 = {6, 7, 6, 8};

        Applicant applicant1 = new Applicant(0, "Shik", "Trim", "Eliseevich", "Yljanovskaya","+375293187096", rating1);
        Applicant applicant2 = new Applicant(1, "Shifrova", "Tanya", "Sergeevna", "Yljanovskaya","+375293183456", rating2);
        Applicant applicant3 = new Applicant(2, "Zibin", "Andrey", "Aleksandrovich", "Ordjonikidze","+3456789876", rating3);
        Applicant applicant4 = new Applicant(3, "Sufle", "Ivan", "Ivanovich", "Oktabrya","+12345678654", rating4);

        Applicant[] applicants = {applicant1, applicant2, applicant3, applicant4};

        int userChoise = 1;
        while(userChoise != 0)
        {
            System.out.printf("==================================================================\n");
            System.out.printf("1 - Print applicants with unsatisfactory rating\n");
            System.out.printf("2 - Print applicants with average rating higher than your input\n");
            System.out.printf("3 - Print the best applicants\n");
            System.out.printf("0 - Exit\n");
            System.out.printf("==================================================================\n");

            userChoise = inputInt();

            switch(userChoise)
            {
                case 0: userChoise = 0;
                    scanner.close();
                    break;

                case 1: printApplicantsWithUnsatisfactoryRating(applicants);
                    break;

                case 2: getApplicantsWithAvgRatingHigher(applicants);
                    break;

                case 3: getBestApplicants(applicants);
                    break;
                
                default:
                    System.out.printf("Incorrect input!\n");
                    break;
            }
        }

    }
}


import java.util.Arrays;

public class Applicant 
{
    private int Id;
    private String Surname;
    private String Name;
    private String Patronymic;
    private String Address;
    private String Phone;
    private int[] Rating;

    public Applicant(int id, String surname, String name, String patronymic, String address, String phone, int[] rating)
    {
        Id = id;
        Surname = surname;
        Name = name;
        Patronymic = patronymic;
        Address = address;
        Phone = phone;
        Rating = Arrays.copyOf(rating, rating.length);
    }

    @Override
    public String toString() {
        return new StringBuilder()
            .append("Applicant: ")
            .append(Surname).append(" ")
            .append(Name).append(" ")
            .append(Patronymic).append(" ")
            .append(Id).append(" ")
            .append(Address).append(" ")
            .append(Phone).append(" ")
            .append(Arrays.toString(Rating))
            .toString();
    }

    public Boolean isSatisfactory()
    {
        Boolean satisfactory = true;
        int unSatisfactoryRating = 5;

        for(int i = 0; i < Rating.length; i++)
        {
            if(Rating[i] <= unSatisfactoryRating)
            {
                satisfactory = false;
                i = Rating.length;
            }
        }

        return satisfactory;
    }

    public float getAverageRating()
    {
        float averageRating = 0.0f;
        float ratingSum = 0.0f;
        int i;

        for(i = 0; i < Rating.length; i++)
        {
            ratingSum += Rating[i];
        }

        averageRating = ratingSum / i;

        return averageRating;
    } 

    public String getSurname()
    {
        return Surname;
    }


}


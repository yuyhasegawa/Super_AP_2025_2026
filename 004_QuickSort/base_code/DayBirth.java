public class DayBirth
{
    int year;
    int month;
    int day;
    String gender;
    int births;
    
    public DayBirth(int year, int month, int day, String gender, int births)
    {
        this.year = year;
        this.month = month;
        this.day = day;
        this.gender = gender;
        this.births = births;
    }
    
    public String getGender()
    {
        return gender;
    }
    
    public int getBirths()
    {
        return births;
    }
    
    public String toString()
    {
        if(day != -1)
            return year + "," + month + "," + day + "," + gender + "," + births;
        return year + "," + month + ",null," + gender + "," + births;
    }
}
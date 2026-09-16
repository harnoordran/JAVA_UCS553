package library.utility;

public class Utility{

    public static boolean validateResourceId(int resourceId){
        return resourceId > 0;
    }

    public static boolean validateFineDays(int overdueDays){
        return overdueDays >= 0;
    }


}
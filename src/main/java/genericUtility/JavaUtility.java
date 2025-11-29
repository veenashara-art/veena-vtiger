
package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/**
* This is an utility class which has functionalities in Java library
* @author QSP
* @version 25-11-03
*/
public class JavaUtility {
/**
* This is a generic method to fetch calender details
* @param pattern
* @return
*/
public String getCalenderDeatials(String pattern)
{
Calendar cal=Calendar.getInstance();
Date d=cal.getTime();
SimpleDateFormat sdf=new SimpleDateFormat(pattern);
String date=sdf.format(d);
return date;
}

/**
* This is a generic method to generate random number
* @param bound
* @return
*/
public int generateRandomNumber(int bound)
{
Random r=new Random();
int num=r.nextInt(bound);
return num;
}

}
package medicare;
public class ValidationUtil {
 private ValidationUtil(){}
 public static String required(String value,String field){if(value==null||value.trim().isEmpty())throw new InvalidInputException(field+" cannot be empty.");return value.trim();}
 public static double positive(double value,String field){if(value<=0)throw new InvalidInputException(field+" must be greater than zero.");return value;}
 public static int positive(int value,String field){if(value<=0)throw new InvalidInputException(field+" must be greater than zero.");return value;}
}

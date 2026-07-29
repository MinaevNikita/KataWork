import java.math.BigInteger;

public class Practicheskaya_1_4_3 {
    public static void isWeekend(String weekday) {
        switch (weekday) {
            case "Saturday":
            case "Sunday":
                System.out.println(3);
                break;

            case "Monday":
            case "Tuesday":
            case "Wednesday":
            case "Thursday":
            case "Friday":
                System.out.println(5);
                break;
        }
    }

    public static void isWeekend(int weekDayNumber) {
        if (weekDayNumber == 1) {
            System.out.println("Monday");
        } else if (weekDayNumber == 2) {
            System.out.println("Tuesday");
        } else if (weekDayNumber == 3) {
            System.out.println("Wednesday");
        } else if (weekDayNumber == 4) {
            System.out.println("Thursday");
        } else if (weekDayNumber == 5) {
            System.out.println("Friday");
        } else if (weekDayNumber == 6) {
            System.out.println("Saturday");
        } else if (weekDayNumber == 7) {
            System.out.println("Sunday");
        }
    }

    public static void checkWeekend(String weekday) {
        boolean days = weekday.equals("Saturday") || weekday.equals("Sunday");
        String text = days ? "Ура, выходной!" : "Надо еще поработать";
        System.out.println(text);
    }

    public int determineGroup(int age) {
        if (age >= 7 && age <= 13) {
            return 1;
        } else if (age >= 14 && age <= 17) {
            return 2;
        } else if (age >= 18 && age <= 65) {
            return 3;
        } else {
            return -1;
        }
    }

    public static BigInteger factorial(int value) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= value; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}
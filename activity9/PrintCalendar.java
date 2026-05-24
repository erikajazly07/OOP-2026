package activity9;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

public class PrintCalendar {
    /** Main method */
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java PrintCalendar <month> <year>");
            System.exit(1);
        }

        try {
            int month = Integer.parseInt(args[0]);
            int year = Integer.parseInt(args[1]);

            // Print month and year
            renderCalendar(month, year);
        } catch (NumberFormatException ex) {
            System.out.println("Error: Month and Year must be integers.");
        }
    }

    public static void renderCalendar(int month, int year) {
        Calendar calendar = new GregorianCalendar(year, month - 1, 1);

        // Header display
        String monthName = calendar.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.US);
        System.out.println("\n      " + monthName + " " + year);
        System.out.println("----------------------------");
        System.out.println(" Sun Mon Tue Wed Thu Fri Sat");

        int startDay = calendar.get(Calendar.DAY_OF_WEEK);
        int totalDays = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);

        for (int i = 1; i < startDay; i++) {
            System.out.print("    ");
        }

        for (int day = 1; day <= totalDays; day++) {
            System.out.printf("%4d", day);

            // Break line at the end of the week (Saturday)
            if ((day + startDay - 1) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println("\n");
    }
}
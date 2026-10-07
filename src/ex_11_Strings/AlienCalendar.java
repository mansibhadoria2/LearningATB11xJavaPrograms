package ex_11_Strings;

public class AlienCalendar {

    public static void main(String[] args) {
        PrintNMonths(2618, 9, 4);
    }

    // Weekday and month data
    static String[] weekNames = {"Za","Xo","Cu","Vo","Bi","Ne","Ma","Lu","Ki"};
    static String[] monthNames = {"Ra","Ta","Ut","Ip","Ok","Py","Ar","Sy","Du","Fi","Gr"};
    static int[] monthDays = {36, 39, 26, 29, 31, 29, 33, 34, 35, 27, 43};

    public static int FirstMonthStartsOn() {
        return 1; // for 'Xo' month
    }

    public static void PrintNMonths(int startYear, int startMonth, int numberOfMonths) {

        int currentYear = startYear;
        int currentMonth = startMonth - 1;
        int startDay = FirstMonthStartsOn();

        for (int i = 0; i < numberOfMonths; i++) {
            boolean isLeap = (currentYear % 11 == 0);
            int days = monthDays[currentMonth];

            // "Du" month loses last day in the leap year
            boolean useStar = false;  // Assuming no star * is needed
            if (currentMonth == 8 && isLeap)
            {
                days = days - 1;
                useStar = true;  // Printing the last day with a star *
            }

            PrintOneMonth(monthNames[currentMonth], currentYear, days, startDay, useStar);
            startDay =(startDay + days)%9;

            currentMonth++;
            if (currentMonth ==11 )
            {
                currentMonth = 0;
                currentYear++;
            }
        }
    }

    private static void PrintOneMonth(String name, int year, int days, int startDay, boolean duStar) {

        PrintHeader(name, year);
        PrintWeekNames();

        int pos = startDay; // pos=1,i.e Day 1 is printed under the correct weekday instead of always starting under 'Za'

        System.out.print("|");
        for (int i = 0; i < pos; i++) {
            System.out.print("    |");
        }

        for (int date = 1; date <= days; date++) {

            if (duStar && date == days) {
                System.out.printf(" *%2d|", date);
            } else {
                System.out.printf(" %2d |", date);
            }

            pos++;

            if (pos == 9) {
                System.out.println();
                System.out.print("|");
                pos = 0;
            }
        }

        System.out.println();
        System.out.println("+-----------------------------------------+");
        System.out.println();
    }

    private static void PrintHeader(String name, int year) {
        System.out.println("+-----------------------------------------+");
        System.out.printf("| %-39s|\n", name + " " + year);
        System.out.println("+-----------------------------------------+");
    }

    private static void PrintWeekNames() {
        System.out.print("|");
        for (int i = 0; i < weekNames.length; i++) {
            System.out.printf(" %-2s |", weekNames[i]);
        }
        System.out.println();
        System.out.println("+-----------------------------------------+");
    }
}

import java.util.ArrayList;
import java.util.Collections;

class Date implements Comparable<Date> {
    private int day;
    private int month;
    private int year;

    private static final String[] MONTH_NAMES = {
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    private static final int[] DAYS_IN_MONTH = {
            0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    public Date() {
        this(1, 1, 2000);
    }

    public Date(int day, int month, int year) {
        if (!isValidDate(day, month, year)) {
            throw new IllegalArgumentException(
                    "Invalid date: " + day + "/" + month + "/" + year
            );
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    private static boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    private static int daysInMonth(int m, int y) {
        if (m == 2 && isLeapYear(y)) {
            return 29;
        }
        return DAYS_IN_MONTH[m];
    }

    public static boolean isValidDate(int d, int m, int y) {
        if (y < 1 || y > 9999) return false;
        if (m < 1 || m > 12) return false;
        return d >= 1 && d <= daysInMonth(m, y);
    }

    public boolean isValidDate() {
        return isValidDate(this.day, this.month, this.year);
    }

    public boolean updateDate(int d, int m, int y) {
        if (!isValidDate(d, m, y)) {
            System.out.println("Error: Cannot update to invalid date " + d + "/" + m + "/" + y);
            return false;
        }
        this.day = d;
        this.month = m;
        this.year = y;
        return true;
    }

    public String getDayOfWeek() {
        int d = this.day;
        int m = this.month;
        int y = this.year;

        // Zeller's congruence (January and February are months 13 and 14 of previous year)
        if (m < 3) {
            m += 12;
            y -= 1;
        }
        int k = y % 100;
        int j = y / 100;
        int h = (d + (13 * (m + 1)) / 5 + k + k / 4 + j / 4 + 5 * j) % 7;

        String[] days = {
                "Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"
        };
        return days[h];
    }

    private long toDays() {
        long total = 0;
        for (int y = 1; y < this.year; y++) {
            total += isLeapYear(y) ? 366 : 365;
        }
        for (int m = 1; m < this.month; m++) {
            total += daysInMonth(m, this.year);
        }
        total += this.day;
        return total;
    }

    public long calculateDifference(Date otherDate) {
        return Math.abs(this.toDays() - otherDate.toDays());
    }

    public void printDate() {
        System.out.println(MONTH_NAMES[month] + " " + day + ", " + year);
    }

    @Override
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return Integer.compare(this.year, other.year);
        }
        if (this.month != other.month) {
            return Integer.compare(this.month, other.month);
        }
        return Integer.compare(this.day, other.day);
    }

    @Override
    public String toString() {
        return MONTH_NAMES[month] + " " + day + ", " + year;
    }
}

public class Task11 {
    public static void main(String[] args) {
        // 1. Creating valid dates
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024); // Valid leap year date
        d1.printDate();
        d2.printDate();

        // 2. Attempting to create an invalid date
        try {
            Date invalid = new Date(29, 2, 2023); // 2023 is not a leap year
            invalid.printDate();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        // 3. Updating a date (invalid and valid attempts)
        d1.updateDate(31, 4, 2023); // Invalid (April has 30 days)
        d1.updateDate(15, 8, 2025); // Valid
        System.out.print("Updated d1: ");
        d1.printDate();

        // 4. Printing the day of the week
        System.out.println(d1 + " is a " + d1.getDayOfWeek());
        System.out.println(d2 + " is a " + d2.getDayOfWeek());

        // 5. Computing difference between two dates
        System.out.println(
                "Difference between " + d1 + " and " + d2 + ": " + d1.calculateDifference(d2) + " days"
        );

        // 6. Sorting an ArrayList<Date> using Collections.sort()
        ArrayList<Date> dates = new ArrayList<>();
        dates.add(new Date(12, 5, 2025));
        dates.add(new Date(3, 1, 2023));
        dates.add(new Date(29, 2, 2024));
        dates.add(new Date(1, 1, 2023));
        dates.add(new Date(12, 5, 2023));

        System.out.println("\nBefore sorting:");
        for (Date d : dates) {
            d.printDate();
        }

        Collections.sort(dates);

        System.out.println("\nAfter sorting:");
        for (Date d : dates) {
            d.printDate();
        }
    }
}
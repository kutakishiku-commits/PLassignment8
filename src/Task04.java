import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Temperature {
    String city;
    int value;

    public Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    public int getTemperature() {
        return value;
    }

    @Override
    public String toString() {
        return city + " " + value;
    }
}

public class Task04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Temperature> records = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            records.add(new Temperature(sc.next(), sc.nextInt()));
        }

        int maxTemp = Integer.MIN_VALUE;
        for (Temperature t : records) {
            if (t.getTemperature() > maxTemp) {
                maxTemp = t.getTemperature();
            }
        }

        for (Temperature t : records) {
            if (t.getTemperature() == maxTemp) {
                System.out.println(t);
            }
        }
        sc.close();
    }
}
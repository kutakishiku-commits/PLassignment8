import java.util.Scanner;

class Rectangle {
    int width;
    int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int area() {
        return width * height;
    }
}

public class Task03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Rectangle[] rects = new Rectangle[n];

        for (int i = 0; i < n; i++) {
            rects[i] = new Rectangle(sc.nextInt(), sc.nextInt());
        }

        for (Rectangle r : rects) {
            System.out.println(r.area());
        }
        sc.close();
    }
}
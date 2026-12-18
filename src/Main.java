import java.util.Scanner;

public class Main {

    private Scanner scanner = new Scanner(System.in);

    private int readInt(String promt) {
        System.out.print(promt);
        while (!scanner.hasNextInt()) {
            System.out.print("Ошибка! Введите целое число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();

    }

    public static void setOrigin(Box<? super TreePoint> box) {
        box.put(new TreePoint(1, 2, 3));
    }

    public void run() {
        int n = 10;
        while (n != 0) {
            n = readInt("Введите номер задачи (1-3), 0-выход:  ");
            switch (n) {

                case 1:
                    System.out.println("Задание 1. 3-4 студент и сравнимое");
                    Student student1 = new Student("Анна", 5, 4, 5);
                    Student student2 = new Student("Иван", 3, 4, 4);

                    int result = student1.compare(student2);
                    System.out.println(result);
                    break;

                case 2: {
                    System.out.println("Задание 2. Начало отсчета");
                    Box<TreePoint> pointBox = new Box<>();
                    Box<Point> baseBox = new Box<>();

                    setOrigin(pointBox);
                    setOrigin(baseBox);

                    System.out.println(pointBox.take());
                    System.out.println(baseBox.take());
                    break;
                }
                case 3:
                    System.out.println("Задание 3. Обобщенные методы");
                    Task3Examples.run();
                    break;
            }
        }
    }
}


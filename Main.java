package Homework11;

import java.util.Scanner;

public class Main {

    public static final String END = "end";

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        PasswordChecker passCheck = new PasswordChecker();

        System.out.print("Введите мин. длину пароля: ");
        String minLength = scan.nextLine();
        System.out.print("Введите макс. допустимое количество повторений символа подряд: ");
        String maxRepeat = scan.nextLine();

        while (true) {
            System.out.print("Введите пароль или end: ");
            String password = scan.nextLine();
            if ((password.toLowerCase()).equals(END)) {
                break;
            } else {
                try {
                    passCheck.setMinLength(Integer.parseInt(minLength));
                    passCheck.setMaxRepeats(Integer.parseInt(maxRepeat));
                    if (passCheck.verify(password)) {
                        System.out.println("Подходит!");
                    } else {
                        System.out.println("Не подходит!");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Не подходит!");
                }
            }
        }
        System.out.print("Программа завершена");
    }
}

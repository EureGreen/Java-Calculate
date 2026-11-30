package ruOivtRectangleCli.ui;


import ruOivtRectangleCli.model.Rectangle;
import ruOivtRectangleCli.util.InputUtils;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner sc;
    private Rectangle rect;

    public ConsoleUI(Scanner sc) {
        this.sc = sc;
    }

    public void run() {
        printHeader();
        readRectangle();          
        menuLoop();               
        System.out.println("До свидания!");
    }

    // шапка и ввод параметров

    private void printHeader() {
        System.out.println("=================================");
        System.out.println("   Rectangle CLI Calculator");
        System.out.println("=================================");
    }

    private void readRectangle() {
        double a = InputUtils.readPositiveDouble(sc, "Введите сторону a: ");
        double b = InputUtils.readPositiveDouble(sc, "Введите сторону b: ");
        this.rect = new Rectangle(a, b);
        System.out.printf("Прямоугольник создан: a = %.2f, b = %.2f%n", a, b);
    }

    // меню

    private void menuLoop() {
        while (true) {
            printMenu();
            int choice = InputUtils.readInt(sc, "Выберите пункт: ");

            switch (choice) {
                case 1 -> showPerimeter();
                case 2 -> showArea();
                case 3 -> showDiagonal();
                case 4 -> showCircumscribedCircle();
                case 5 -> showInscribedCircle();
                case 6 -> readRectangle();         
                case 7 -> { return; }              
                default -> System.out.println("Нет такого пункта. Попробуйте ещё раз.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("--- Меню ---");
        System.out.printf("Текущий прямоугольник: a = %.2f, b = %.2f%n",
                rect.getA(), rect.getB());
        System.out.println("1. Периметр");
        System.out.println("2. Площадь");
        System.out.println("3. Диагональ");
        System.out.println("4. Длина описанной окружности (C = π·d)");
        System.out.println("5. Радиус вписанной окружности (только для квадрата)");
        System.out.println("6. Ввести новые параметры");
        System.out.println("7. Выход");
    }

    // действия меню

    private void showPerimeter() {
        System.out.printf("Периметр: %.2f%n", rect.perimeter());
        InputUtils.pause(sc);
    }

    private void showArea() {
        System.out.printf("Площадь: %.2f%n", rect.area());
        InputUtils.pause(sc);
    }

    private void showDiagonal() {
        System.out.printf("Диагональ: %.2f%n", rect.diagonal());
        InputUtils.pause(sc);
    }

    private void showCircumscribedCircle() {
        double c = Math.PI * rect.diagonal();
        System.out.printf("Длина описанной окружности: %.2f%n", c);
        InputUtils.pause(sc);
    }

    private void showInscribedCircle() {
        if (!rect.isSquare()) {
            System.out.println("Вписанная окружность существует только для квадрата");
            InputUtils.pause(sc);
            return;
        }
        System.out.printf("Радиус вписанной окружности: %.2f%n",
                rect.inscribedCircleRadius());
        InputUtils.pause(sc);
    }
}
package com.task.res;

import java.util.Scanner;

public class Result {
    /*
   Написать программу, которая принимает на вход два целых числа (a и b) и совершает с ними следующие действия:
 - сравнивает эти два числа и возвращает результат сравнения путем вывода в консоль одного из вариантов: "a > b", "a < b" или "a = b";
 - совершает с этими числами операции сложения, вычитания, деления и умножения и результат выводит в консоль.
  **/
    public static void task1()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число a:");
        int a = scanner.nextInt();
        System.out.println("Введите число b:");
        int b = scanner.nextInt();

        // по условиям сказано одного из вариантов: "a > b", "a < b" или "a = b"; сделал 2 сразу прошу не ругать.
        if(a==b) {System.out.println("Числа a==b");}
        else if (a>b) {System.out.println("Число a>b");}
        else {System.out.println("Число a<b");}

        System.out.println("Выберите операцию: 1)Сложения, 2)Вычитание a-b, 3)Вычитание b-a, 4) Умножения, 5) Деления a/b, 6) Деления b/a");
        int chose = scanner.nextInt();

        try {
            switch (chose) {
                case 1:  {
                    int sum = a+b;
                    System.out.println(sum);
                    break;
                }
                case 2: {
                    int sub = a-b;
                    System.out.println(sub);
                    break;
                }
                case 3: {
                    int sub = b-a;
                    System.out.println(sub);
                    break;
                }
                case 4:  {
                    int multip = a*b;
                    System.out.println(multip);
                    break;
                }
                case 5:  {
                    int divisions = a/b;
                    System.out.println(divisions);
                    break;
                }
                case 6: {
                    int divisions = b/a;
                    System.out.println(divisions);
                    break;
                }
            }
        }
        catch (Exception e) {System.out.println("Неверно выполнена операция"+e.getMessage());}

    }

    /*  Написать программу, которая принимает на вход две строки (a и b) и сравнивает их.
     В результате сравнения в консоль должно быть выведено одно из сообщений:
     "Строки неидентичны" или "Строки идентичны" **/
    public static  void task2()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первую строку:");
        String str1 = scanner.nextLine();

        System.out.println("Введите вторую строку:");
        String str2 = scanner.nextLine();

        if (str1.equals(str2)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        scanner.close();
    }
    /* Задан массив целых чисел: [1, 2, 3, 4, 5, 6, 7, 8, 9,10]
    необходимо написать программу, которая выведет в консоль все чётные числа.
     **/
    public static  void task3()
    {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Чётные числа из массива:");
        for (int number : numbers) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }
        }
        System.out.println();
    }
}


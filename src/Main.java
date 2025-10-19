//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        //case №1

        int age = 18;

        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний \n");
        } else {
            System.out.println("Если возраст человека равен " + age + " то не достиг совершеннолетия, нужно немного подождать \n");
        }

        //case №2

        int temp = -1;
        if (temp < 5) {
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку \n");
        } else {
            System.out.println("На улице " + temp + " градусов, можно идти без шапки \n");
        }

        //case №3

        int speed = 55;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф \n");
        } else {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно \n");
        }

        //case №4

        /** Воспользуемся встроенной библиотекой Java - Random. Создадим объект random, где будем хранить случайное число в диапазоне от 0 до 100, генерируемое методом nexInt.
         * Так будет интересней :) */
        Random random = new Random();
        int newAge  = random.nextInt(65);

        if (newAge >= 2 && newAge <= 6) {
            System.out.println("Если возраст человека равен " + newAge + ", то ему нужно ходить в детский сад \n");
        } else if (newAge >= 7 && newAge <= 17) {
            System.out.println("Если возраст человека равен " + newAge + ", то ему нужно ходить в школу \n");
        } else if (newAge >= 18 && newAge <= 24) {
            System.out.println("Если возраст человека равен " + newAge + ", то ему нужно ходить в университет \n");
        } else {
            System.out.println("Если возраст человека равен " + newAge + ", то ему нужно ходить на работу \n");
        }

        //case №5

        Random random1 = new Random();
        int childAge  = random.nextInt(14);

        if (childAge <= 5) {
            System.out.println("Если возраст ребенка равен " + childAge + ", то ему нельзя кататься на аттракционе \n");
        } else if (childAge > 5 && childAge <= 14) {
            System.out.println("Если возраст ребенка равен " + childAge + ", то ему можно кататься на аттракционе в сопровождении взрослого \n");
        } else {
            System.out.println("Если возраст ребенка равен " + childAge + ", то ему можно кататься на аттракционе без сопровождения взрослого \n");
        }

        //case №6

        Random random2 = new Random();
        int numberOfOccupiedSeats  = random.nextInt(102);

        if (numberOfOccupiedSeats <= 60) {
            System.out.println("Свободные места есть. Сидячих: " + (60 - numberOfOccupiedSeats) + "Стоячих: 42 \n");
        } else if (numberOfOccupiedSeats > 60 && numberOfOccupiedSeats <= 102) {
            System.out.println("Свободные места есть. Сидячих: 0. Стоячих: " + (102 - numberOfOccupiedSeats) + "\n");
        } else {
            System.out.println("Свободные мест нет. \n");
        }

        //case №6

        int one = 200;
        int two = 100;
        int three = 300;

        if (one > two && one > three) {
            System.out.println("Число one" + one + "самое большое");
        } else if (two > three) {
            System.out.println("Число two" + two + "самое большое");
        } else {
            System.out.println("Число three" + three + "самое большое");
        }
    }
}
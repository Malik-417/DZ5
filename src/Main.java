public class Main {
    public static void main(String[] args) {

        IO.println("Задача 1");

      byte clientOS = 0;// (0 — iOS, 1 — Android)
        if (clientOS == 0) {
            IO.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            IO.println("Установите версию приложения для Android по ссылке");
        }

        IO.println("Задача 2");

        int clientDeviceYear = 2014;
        if (clientOS == 0 && clientDeviceYear >= 2015) {
            IO.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear >= 2015) {
            IO.println("Установите версию приложения для Android по ссылке");
        } else if (clientOS == 0 && clientDeviceYear < 2015) {
            IO.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            IO.println("Установите облегченную версию приложения для Android по ссылке");
        }

        IO.println("Задача 3");

        int year = 2024;
        if ((year > 1584 && year %4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            IO.println("год является високосным");
        } else {
            IO.println("год не является високосным");
        }

        IO.println("Задача 4");

        int deliveryDistance = 95;
        int deliveryDays = 1;
        if (deliveryDistance <= 20) {
            IO.println("Потребуется дней: "+deliveryDays);
        } else if (deliveryDistance <= 60 && deliveryDistance >= 20) {
            deliveryDays+=1;
            IO.println("Потребуется дней: "+deliveryDays);
        }  else if (deliveryDistance <= 100  && deliveryDistance > 60) {
            deliveryDays+=2;
            IO.println("Потребуется дней: "+deliveryDays);
        } else{
            IO.println("Свыше 100 км доставки нет");
        }


        IO.println("Задача 5");

        byte monthNumber = 12;
        switch (monthNumber) {
            case 1:
            case 2:
                IO.println("Зима");
                break;
            case 3:
            case 4:
            case 5:
                IO.println("Весна");
                break;
            case 6:
            case 7:
            case 8:
                IO.println("Лето");
                break;
            case 9:
            case 10:
            case 11:
                IO.println("Осень");
                break;
            case 12:
                IO.println("Зима");
                break;
                default:
                    IO.println("Нет такого месяца");
        }
    }
}
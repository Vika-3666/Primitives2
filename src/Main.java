public class Main {
    public static void main(String[] args) {
        // Начальный баланс счёта клиента (можно изменить)
        int initialBalance = 100;
        // Сумма пополнения счёта (можно изменить)
        int rechargeAmount = 1100;

        // Переменная для хранения количества бонусных рублей
        int bonus = 0;

        // Проверяем, превышает ли сумма пополнения 1000 рублей
        if (rechargeAmount > 1000) {
            // Рассчитываем бонус: 1 рубль за каждые полные 100 рублей пополнения
            bonus = rechargeAmount / 100;
        }

        // Рассчитываем итоговую сумму на счёте
        int finalBalance = initialBalance + rechargeAmount + bonus;

        // Выводим результаты на экран
        System.out.println("Начальная сумма на счету: " + initialBalance + " руб.");
        System.out.println("Сумма пополнения: " + rechargeAmount + " руб.");
        System.out.println("Бонусные рубли: " + bonus + " руб.");
        System.out.println("Итоговая сумма на счету: " + finalBalance + " руб.");
    }
}
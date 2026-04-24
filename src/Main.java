public class Main {
    public static void main(String[] args) {
        // Начальный счет
        int initialBalance = 100; // 100 рублей

        // Сумма пополнения
        int пополнениеAmount = 300; // 300 рублей

        // Рассчитываем сумму бонуса
        int bonus = (пополнениеAmount > 1000) ? (пополнениеAmount / 100) : 0;

        // Итоговый счет
        int итоговыйBalance = initialBalance + пополнениеAmount + bonus;

        // Выводим результат
        System.out.println("Итоговый баланс: " + итоговыйBalance + " рублей");
        System.out.println("Количество бонусных рублей: " + bonus + " рублей");

    // Начальные данные: сумма на текущем счету клиента
        initialBalance = 100;
    // Сумма пополнения
    int replenishment = 1100; // например, 1100 рублей

    // Рассчитываем сумму бонуса
        bonus = (replenishment / 100) * 1;

    // Итоговый счёт
        итоговыйBalance = initialBalance + replenishment + bonus;

    // Выводим результат
        System.out.println("Итоговый счёт: " + итоговыйBalance + " рублей");
        System.out.println("Бонусные рубли: " + bonus + " рублей");
}
}
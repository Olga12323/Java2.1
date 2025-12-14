public class Main {
    public static void main(String[] args) {
        // Переменная для хранения стоимости билета
        int ticketPrice = 13676;

        // Переменная для хранения количества рублей для одной бонусной мили
        int rublesPerMile = 20;

        // Рассчитываем количество бонусных миль
        int bonusMiles = ticketPrice / rublesPerMile;

        // Выводим результат на экран
        System.out.println("За покупку билета стоимостью " + ticketPrice + " рублей начислено " + bonusMiles + " бонусных миль.");
    }
}
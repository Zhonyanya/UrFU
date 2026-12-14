package languages.lab4.TicketTask;

public class Main {
    public static void main(String[] args) {
        Ticket[] tickets = new Ticket[6];

        tickets[0] = new TrainTicket("T001", "Иванов", 500, "2026-12-05", 3);
        tickets[1] = new TrainTicket("T002", "Петров", 600, "2026-12-06", 5);

        tickets[2] = new AirTicket("A001", "Сидоров", 3000, "2026-12-10", 25);
        tickets[3] = new AirTicket("A002", "Козлов", 4000, "2026-12-11", 15);

        tickets[4] = new TheaterTicket("TH001", "Смирнов", 1500, "2026-12-15", "VIP");
        tickets[5] = new TheaterTicket("TH002", "Волков", 1500, "2026-12-15", "эконом");

        double totalSum = 0;

        System.out.println("Список билетов");

        for (Ticket ticket : tickets) {
            // общий переопределённый метод
            double finalPrice = ticket.calculateFinalPrice();

            // объекты через toString()
            System.out.println(ticket);
            System.out.println("  Финальная цена: " + finalPrice);
            System.out.println();

            totalSum += finalPrice;
        }

        // Выводим общий результат
        System.out.println("Общий результат");
        System.out.println("Сумма всех финальных цен: " + totalSum);
        System.out.println("Способ расчёта:");
        System.out.println("- TrainTicket: цена + 50 (доплата за место)");
        System.out.println("- AirTicket: цена + 100 * (вес багажа - 20), если багаж > 20 кг");
        System.out.println("- TheaterTicket: цена * коэффициент (VIP=2.0, стандарт=1.0, эконом=0.7)");

    }
}
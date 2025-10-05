package string_and_dates;

import java.util.Scanner;

public class UserMenu {
    private FinancialAccounting accounting;
    private Scanner scanner;

    public UserMenu() {
        accounting = new FinancialAccounting();
        scanner = new Scanner(System.in);
    }

    public void start() {
        printHelp();

        while (true) {
            System.out.print("\nВведите команду или транзакцию: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("EXIT")) {
                generateReport();
                System.out.println("Программа завершена.");
                break;
            } else if (input.equalsIgnoreCase("HELP")) {
                printHelp();
            } else if (input.equalsIgnoreCase("REPORT")) {
                generateReport();
            } else if (!input.isEmpty()) {
                try {
                    Transaction transaction = Transaction.fromString(input);
                    accounting.addTransaction(transaction);
                    System.out.println("Транзакция добавлена: " + transaction.description());
                } catch (Exception e) {
                    System.out.println("Ошибка в формате данных. Проверьте правильность ввода.");
                    System.out.println("Формат: Описание; Сумма; ТИП; Дата");
                    System.out.println("Пример: Билет на Марс; 2499.99; EXPENSE; 24.03.2036");
                }
            }
        }
    }

    private void printHelp() {
        System.out.println("=== ФИНАНСОВЫЙ УЧЕТ ===");
        System.out.println("Доступные команды:");
        System.out.println("HELP   - показать эту справку");
        System.out.println("REPORT - показать финансовый отчет");
        System.out.println("EXIT   - выйти из программы");
        System.out.println("\nДля добавления транзакции используйте формат:");
        System.out.println("Описание; Сумма; ТИП; Дата");
        System.out.println("Пример: Билет на Марс; 2499.99; EXPENSE; 24.03.2036");
    }

    private void generateReport() {
        System.out.println("\n=== ФИНАНСОВЫЙ ОТЧЕТ ===");
        System.out.printf("Сумма доходов:  %.2f%n", accounting.getTotalIncome());
        System.out.printf("Сумма расходов: %.2f%n", accounting.getTotalExpense());
        System.out.printf("Баланс:         %.2f%n", accounting.getBalance());

        System.out.println("\nПоследние операции:");
        System.out.println("Описание                 |    Сумма | Тип     | Дата");
        System.out.println("-------------------------+----------+---------+------------");

        Transaction[] lastTransactions = accounting.getLastTransactions();
        for (Transaction t : lastTransactions) {
            if (t != null) {
                System.out.println(t);
            }
        }
    }
}
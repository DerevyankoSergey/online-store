import models.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Тестовые данные (можно расширить)
        Category electronics = new Category(1, "Электроника");
        Category books = new Category(2, "Книги");

        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Смартфон", 599.99, electronics));
        products.add(new Product(2, "Ноутбук", 1299.99, electronics));
        products.add(new Product(3, "Книга: Основы Java", 29.99, books));

        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1, "Алиса", 1500.0));
        customers.add(new Customer(2, "Боб", 800.0));
        customers.add(new Customer(3, "Чарли", 2000.0));

        StoreService service = new StoreService();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в консольное приложение Интернет-магазина");

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Найти товары по категории (введите ID категории)");
            System.out.println("2. Отфильтровать покупателей по сумме покупок (> минимальная сумма)");
            System.out.println("3. Выход");
            System.out.print("Выберите опцию: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Введите ID категории (1=Электроника, 2=Книги): ");
                int catId = scanner.nextInt();
                Category searchCat = new Category(catId, "");  // Имя не важно для поиска
                List<Product> found = service.findByCategory(products, searchCat);
                System.out.println("Найденные товары:");
                for (Product p : found) {
                    System.out.println(p);
                }
            } else if (choice == 2) {
                System.out.print("Введите минимальную сумму покупок: ");
                double minSum = scanner.nextDouble();
                List<Customer> filtered = service.filterByPurchases(customers, minSum);
                System.out.println("Отфильтрованные покупатели:");
                for (Customer c : filtered) {
                    System.out.println(c);
                }
            } else if (choice == 3) {
                System.out.println("Выход...");
                break;
            } else {
                System.out.println("Неверная опция");
            }
        }
        scanner.close();
    }
}
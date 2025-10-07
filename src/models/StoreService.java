package models;

import java.util.ArrayList;
import java.util.List;

public class StoreService {
    /**
     * Поиск товаров по категории.
     * @param products Список всех товаров.
     * @param category Категория для поиска.
     * @return Список товаров в указанной категории.
     */
    public List<Product> findByCategory(List<Product> products, Category category) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().getId() == category.getId()) {
                result.add(p);
            }
        }
        return result;
    }

    /**
     * Фильтрация покупателей по сумме покупок (> minSum).
     * @param customers Список всех покупателей.
     * @param minSum Минимальная сумма для фильтра.
     * @return Список покупателей с суммой > minSum.
     */
    public List<Customer> filterByPurchases(List<Customer> customers, double minSum) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : customers) {
            if (c.getPurchasesSum() > minSum) {
                result.add(c);
            }
        }
        return result;
    }
}
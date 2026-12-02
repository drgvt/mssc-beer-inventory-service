/*
 * mssc-beer-inventory-service — это складской микросервис, который ведёт учёт
 * партий и остатков пива на складе, отдает текущее количество банок по REST-запросам
 * (beer-service), пополняет запасы после новых варок (new-inventory) и резервирует или
 * возвращает пиво при оформлении и отмене заказов (allocate-order, deallocate-order)
 */
package guru.sfg.beer.inventory.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BeerInventoryApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeerInventoryApplication.class, args);
    }

}

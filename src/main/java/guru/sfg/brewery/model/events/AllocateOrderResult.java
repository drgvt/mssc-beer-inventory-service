/*
 * Этот DTO-класс представляет собой ответное JMS-сообщение от склада
 * (inventory-service -> order-service в очередь allocate-order-response),
 * которое возвращает заказ BeerOrderDto с проставленным количеством
 * зарезервированных банок и флагами, произошла ли ошибка (allocationError)
 * или не хватило запасов для полного резервирования (pendingInventory).
 */
package guru.sfg.brewery.model.events;

import guru.sfg.brewery.model.BeerOrderDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Created by jt on 12/3/19.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AllocateOrderResult {
    private BeerOrderDto beerOrderDto;
    private Boolean allocationError = false;
    private Boolean pendingInventory = false;
}

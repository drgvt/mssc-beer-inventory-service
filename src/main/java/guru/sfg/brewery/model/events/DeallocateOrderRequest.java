/*
 * Этот DTO-класс представляет собой JMS-сообщение с запросом на отмену
 * резервирования (возврат пива обратно на склад при отмене заказа),
 * которое beer-order-service отправляет в очередь deallocate-order с
 * вложенным заказом BeerOrderDto.
 */

package guru.sfg.brewery.model.events;

import guru.sfg.brewery.model.BeerOrderDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Created by jt on 2/29/20.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeallocateOrderRequest {
    private BeerOrderDto beerOrderDto;
}

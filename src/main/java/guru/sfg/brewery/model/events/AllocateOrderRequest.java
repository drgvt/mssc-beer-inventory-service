/*
 * Этот DTO-класс представляет собой JMS-сообщение с запросом на резервирование (аллокацию)
 * пива на складе, которое beer-order-service отправляет в очередь allocate-order с вложенным
 * заказом BeerOrderDto.
 */

package guru.sfg.brewery.model.events;

import guru.sfg.brewery.model.BeerOrderDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Created by jt on 12/2/19.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AllocateOrderRequest {
    private BeerOrderDto beerOrderDto;
}

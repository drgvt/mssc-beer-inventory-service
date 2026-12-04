/*
 * Этот слушатель принимает из очереди allocate-order запрос на резервирование заказа
 * (AllocateOrderRequest), пытается списать нужное количество банок через
 * allocationService.allocateOrder(...), формирует ответ AllocateOrderResult с флагами
 * нехватки запасов (pendingInventory) или сбоя (allocationError) и отправляет его обратно
 * в очередь allocate-order-response.
 */
package guru.sfg.beer.inventory.service.services;

import guru.sfg.beer.inventory.service.config.JmsConfig;
import guru.sfg.brewery.model.events.AllocateOrderRequest;
import guru.sfg.brewery.model.events.AllocateOrderResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

/**
 * Created by jt on 12/3/19.
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class AllocationListener {
    private final AllocationService allocationService;
    private final JmsTemplate jmsTemplate;

    @JmsListener(destination = JmsConfig.ALLOCATE_ORDER_QUEUE)
    public void listen(AllocateOrderRequest request){
        AllocateOrderResult.AllocateOrderResultBuilder builder = AllocateOrderResult.builder();
        builder.beerOrderDto(request.getBeerOrderDto()); // сборка билдером поэтапно

        try{
            Boolean allocationResult = allocationService.allocateOrder(request.getBeerOrderDto());

            if (allocationResult){
                builder.pendingInventory(false); // все ок, пива хватило
            } else {
                builder.pendingInventory(true); // есть pending
            }

            builder.allocationError(false); // true - это когда что-то упало
        } catch (Exception e){
            log.error("Allocation failed for Order Id:" + request.getBeerOrderDto().getId());
            builder.allocationError(true);
        }

        jmsTemplate.convertAndSend(JmsConfig.ALLOCATE_ORDER_RESPONSE_QUEUE,
                builder.build()); // завершение сборки

    }
}

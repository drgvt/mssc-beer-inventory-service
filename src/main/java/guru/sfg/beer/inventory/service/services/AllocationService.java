package guru.sfg.beer.inventory.service.services;


import guru.sfg.brewery.model.BeerOrderDto;

/**
 * Created by jt on 2019-09-09.
 */
public interface AllocationService {

    Boolean allocateOrder(BeerOrderDto beerOrderDto);

    void deallocateOrder(BeerOrderDto beerOrderDto); // если заказ отменен или не прошел дальнейшую обработку
}

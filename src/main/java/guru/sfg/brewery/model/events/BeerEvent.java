/*
 * Идентично BeerEvent в beer-service - это идентичная копия одного и того же
 * базового класса в пакете guru.sfg.brewery.model.events, необходимая обоим
 * сервисам, чтобы их наследник NewInventoryEvent имел одинаковую структуру и
 * полное имя класса при передаче через ActiveMQ.
 */

package guru.sfg.brewery.model.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Created by jt on 2019-07-21.
 */
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class BeerEvent implements Serializable {

    static final long serialVersionUID = -5781515597148163111L;

    private BeerDto beerDto;
}

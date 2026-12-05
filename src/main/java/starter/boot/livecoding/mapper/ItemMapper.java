package starter.boot.livecoding.mapper;

import org.springframework.stereotype.Component;
import starter.boot.livecoding.dto.request.RequestItem;
import starter.boot.livecoding.dto.response.ResponseDelete;
import starter.boot.livecoding.dto.response.ResponseItem;
import starter.boot.livecoding.model.Item;

@Component
public class ItemMapper {

    public Item toEntity(RequestItem request) {
        Item item = new Item();
        item.setName(request.getName());
        item.setCapacity(request.getCapacity());
        return item;
    }

    public ResponseItem toResponse(Item item) {
        ResponseItem response = new ResponseItem();
        response.setName(item.getName());
        response.setCapacity(item.getCapacity());
        return response;
    }

    public ResponseDelete toDelete(RequestItem request) {
        ResponseDelete response = new ResponseDelete();
        response.setName(request.getName());
        response.setCapacity(request.getCapacity());
        return response;
    }
}

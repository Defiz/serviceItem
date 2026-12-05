package starter.boot.livecoding.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import starter.boot.livecoding.dto.request.RequestItem;
import starter.boot.livecoding.dto.response.ResponseDelete;
import starter.boot.livecoding.dto.response.ResponseExistense;
import starter.boot.livecoding.dto.response.ResponseItem;
import starter.boot.livecoding.mapper.ItemMapper;
import starter.boot.livecoding.model.Item;
import starter.boot.livecoding.repository.ItemRepository;

import java.util.Optional;

@Service
public class ItemService {

    private static final Boolean ITEM_NOT = false;
    private static final Boolean ITEM_EXIST = true;
    private static final Integer DEF_COUNT = 0;

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Autowired
    public ItemService(ItemRepository itemRepository, ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
    }

    public ResponseItem createItem(RequestItem request) {
        Optional<Item> existedItemOptional = itemRepository.findByName(request.getName());
        if (existedItemOptional.isPresent()) {
            Item item = existedItemOptional.get();
            item.setCapacity(item.getCapacity() + request.getCapacity());
            return itemMapper.toResponse(itemRepository.save(item));
        }
        Item newItem = itemRepository.save(itemMapper.toEntity(request));
        return itemMapper.toResponse(newItem);
    }

    public ResponseExistense existItems(RequestItem request) {
        Optional<Item> itemExist = itemRepository.findByName(request.getName());
        if (itemExist.isEmpty()) {
            return new ResponseExistense(ITEM_NOT, DEF_COUNT);
        }
        Item item = itemExist.get();
        if (notEnough(item, request)) {
            return new ResponseExistense(ITEM_NOT, item.getCapacity());
        }
        return new ResponseExistense(ITEM_EXIST, request.getCapacity());
    }

    public ResponseDelete deleteItem(RequestItem request) {
        Optional<Item> itemExist = itemRepository.findByName(request.getName());
        if (itemExist.isEmpty() || notEnough(itemExist.get(), request)) {
            return new ResponseDelete(ITEM_NOT, request.getName(), request.getCapacity());
        }
        Item item = itemExist.get();
        item.setCapacity(item.getCapacity() - request.getCapacity());
        itemRepository.save(item);
        ResponseDelete response = itemMapper.toDelete(request);
        response.setSuccess(true);
        return response;
    }

    private boolean notEnough(Item item, RequestItem request) {
        return item.getCapacity() < request.getCapacity();
    }
}

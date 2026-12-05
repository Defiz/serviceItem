package starter.boot.livecoding.ItemService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import starter.boot.livecoding.dto.request.RequestItem;
import starter.boot.livecoding.dto.response.ResponseDelete;
import starter.boot.livecoding.dto.response.ResponseExistense;
import starter.boot.livecoding.dto.response.ResponseItem;
import starter.boot.livecoding.mapper.ItemMapper;
import starter.boot.livecoding.model.Item;
import starter.boot.livecoding.repository.ItemRepository;
import starter.boot.livecoding.service.ItemService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @Spy
    private ItemMapper itemMapper;

    @InjectMocks
    private ItemService itemService;


    @Test
    public void test_createItem_whenItemExist() {
        RequestItem request = new RequestItem("fish", 3);
        Item item = new Item("fish", 3);
        when(itemRepository.findByName(request.getName())).thenReturn(Optional.of(item));
        when(itemRepository.save(item)).thenReturn(item);

        ResponseItem result = itemService.createItem(request);

        assertEquals("fish", result.getName());
        assertEquals(6, result.getCapacity());
        verify(itemRepository).save(item);
    }

    @Test
    public void test_createItem_whenItemNotExist() {
        RequestItem request = new RequestItem("fish", 3);
        when(itemRepository.findByName(request.getName())).thenReturn(Optional.empty());
        when(itemRepository.save(any(Item.class))).thenAnswer(i -> i.getArgument(0));

        ResponseItem result = itemService.createItem(request);

        assertEquals("fish", result.getName());
        assertEquals(3, result.getCapacity());
        verify(itemRepository).save(any(Item.class));
    }

    @Test
    public void test_existItems_whenItemNotExist() {
        RequestItem request = new RequestItem("fish", 3);
        when(itemRepository.findByName(request.getName())).thenReturn(Optional.empty());

        ResponseExistense result = itemService.existItems(request);

        assertEquals(false, result.getExist());
        assertEquals(0, result.getCount());
        verify(itemRepository).findByName(request.getName());
    }

    @Test
    public void test_existItems_whenRequestCapacityMore() {
        RequestItem request = new RequestItem("fish", 10);
        Item item = new Item("fish", 3);
        when(itemRepository.findByName(request.getName())).thenReturn(Optional.of(item));

        ResponseExistense result = itemService.existItems(request);

        assertEquals(false, result.getExist());
        assertEquals(3, result.getCount());
        verify(itemRepository).findByName(request.getName());
    }

    @Test
    public void test_existItems_whenItemCapacityMore() {
        RequestItem request = new RequestItem("fish", 3);
        Item item = new Item("fish", 10);
        when(itemRepository.findByName(request.getName())).thenReturn(Optional.of(item));

        ResponseExistense result = itemService.existItems(request);

        assertEquals(true, result.getExist());
        assertEquals(3, result.getCount());
        verify(itemRepository).findByName(request.getName());
    }

    @Test
    public void test_deleteItem_whenItemNotExist() {
        RequestItem request = new RequestItem("fish", 3);
        when(itemRepository.findByName(request.getName())).thenReturn(Optional.empty());

        ResponseDelete result = itemService.deleteItem(request);

        assertEquals(false, result.getSuccess());
        assertEquals("fish", result.getName());
        assertEquals(3, result.getCapacity());
        verify(itemRepository).findByName(request.getName());
        verify(itemRepository, never()).save(any());
    }

    @Test
    public void test_deleteItem_whenRequestCapacityMore() {
        RequestItem request = new RequestItem("fish", 4);
        Item item = new Item("fish", 3);
        when(itemRepository.findByName(request.getName())).thenReturn(Optional.of(item));

        ResponseDelete result = itemService.deleteItem(request);

        assertEquals(false, result.getSuccess());
        assertEquals("fish", result.getName());
        assertEquals(4, result.getCapacity());
        verify(itemRepository).findByName(request.getName());
        verify(itemRepository, never()).save(any());
    }

    @Test
    public void test_deleteItem_whenResponseCapacityMore() {
        RequestItem request = new RequestItem("fish", 3);
        Item item = new Item("fish", 10);
        when(itemRepository.findByName(request.getName())).thenReturn(Optional.of(item));

        ResponseDelete result = itemService.deleteItem(request);

        assertEquals(true, result.getSuccess());
        assertEquals("fish", result.getName());
        assertEquals(3, result.getCapacity());
        assertEquals(7, item.getCapacity());
        verify(itemRepository).findByName(request.getName());
        verify(itemRepository).save(item);
    }
}


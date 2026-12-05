package starter.boot.livecoding.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import starter.boot.livecoding.dto.request.RequestItem;
import starter.boot.livecoding.dto.response.ResponseDelete;
import starter.boot.livecoding.dto.response.ResponseExistense;
import starter.boot.livecoding.dto.response.ResponseItem;
import starter.boot.livecoding.service.ItemService;

@RestController
public class ItemController {

    private final ItemService itemService;

    @Autowired
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping("/item")
    public ResponseEntity<ResponseItem> createItem(@RequestBody RequestItem request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.createItem(request));
    }

    @GetMapping("/items")
    public ResponseEntity<ResponseExistense> existItems(@RequestBody RequestItem request) {
        return ResponseEntity.status(HttpStatus.OK).body(itemService.existItems(request));
    }

    @DeleteMapping("/item")
    public ResponseEntity<ResponseDelete> deleteItem(@RequestBody RequestItem request) {
        return ResponseEntity.status(HttpStatus.OK).body(itemService.deleteItem(request));
    }
}

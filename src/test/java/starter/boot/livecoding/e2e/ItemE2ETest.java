package starter.boot.livecoding.e2e;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import starter.boot.livecoding.dto.request.RequestItem;
import starter.boot.livecoding.model.Item;
import starter.boot.livecoding.repository.ItemRepository;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ItemE2ETest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ItemRepository itemRepository;

    @BeforeEach
    void setUp() {
        itemRepository.deleteAll();
    }

    @Test
    void createExistDelete_fullFlow() throws Exception {
        String body = objectMapper.writeValueAsString(new RequestItem("fish", 3));

        mockMvc.perform(post("/item")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("fish"))
                .andExpect(jsonPath("$.capacity").value(3));

        Item saved = itemRepository.findByName("fish").orElseThrow();
        assertEquals(3, saved.getCapacity());

        mockMvc.perform(get("/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.exist").value(true))
                .andExpect(jsonPath("$.count").value(3));

        mockMvc.perform(delete("/item")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.name").value("fish"))
                .andExpect(jsonPath("$.capacity").value(3));

        Item deleteItem = itemRepository.findByName("fish").orElseThrow();
        assertEquals(0, deleteItem.getCapacity());
    }
}

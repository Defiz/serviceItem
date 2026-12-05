package starter.boot.livecoding.dto.response;

public class ResponseItem {

    private String name;

    private Integer capacity;

    public ResponseItem(String name, Integer capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public ResponseItem() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
}

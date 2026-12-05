package starter.boot.livecoding.dto.request;

public class RequestItem {

    private String name;

    private Integer capacity;

    public RequestItem(String name, Integer capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public RequestItem() {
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

package starter.boot.livecoding.dto.response;

public class ResponseDelete {

    private Boolean success;

    private String name;

    private Integer capacity;

    public ResponseDelete(Boolean success, String name, Integer capacity) {
        this.success = success;
        this.name = name;
        this.capacity = capacity;
    }

    public ResponseDelete(Boolean success, Integer capacity) {
        this.success = success;
        this.capacity = capacity;
    }

    public ResponseDelete() {
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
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

package starter.boot.livecoding.dto.response;

public class ResponseExistense {

    private Boolean exist;

    private Integer count;

    public ResponseExistense(Boolean exist, Integer count) {
        this.exist = exist;
        this.count = count;
    }

    public ResponseExistense() {
    }

    public Boolean getExist() {
        return exist;
    }

    public void setExist(Boolean exist) {
        this.exist = exist;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}

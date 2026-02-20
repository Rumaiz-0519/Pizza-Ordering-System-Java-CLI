public class CustomizationRequest {
    private String requestType;
    private Object data;

    public CustomizationRequest(String requestType, Object data) {
        this.requestType = requestType;
        this.data = data;
    }

    public String getRequestType() { return requestType; }
    public Object getData() { return data; }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public void setData(Object data) {
        this.data = data;
    }
}

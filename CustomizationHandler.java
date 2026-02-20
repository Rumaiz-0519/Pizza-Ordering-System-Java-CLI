public abstract class CustomizationHandler {
    protected CustomizationHandler nextHandler;

    public void setNextHandler(CustomizationHandler handler) {
        this.nextHandler = handler;
    }

    public abstract void handle(CustomizationRequest request);
}

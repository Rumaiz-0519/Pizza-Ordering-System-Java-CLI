public class ToppingsCustomizationHandler extends CustomizationHandler {
    @Override
    public void handle(CustomizationRequest request) {
        if ("TOPPING".equalsIgnoreCase(request.getRequestType())) {
            Topping topping = (Topping) request.getData();
            System.out.println("Processing topping customization: " + topping);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        }
    }
}

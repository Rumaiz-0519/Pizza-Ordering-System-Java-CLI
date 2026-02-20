public class CheeseCustomizationHandler extends CustomizationHandler {
    @Override
    public void handle(CustomizationRequest request) {
        if ("CHEESE".equalsIgnoreCase(request.getRequestType())) {
            Cheese cheese = (Cheese) request.getData();
            System.out.println("Processing cheese customization: " + cheese);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        }
    }
}

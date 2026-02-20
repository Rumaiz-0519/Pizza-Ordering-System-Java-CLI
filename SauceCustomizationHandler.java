public class SauceCustomizationHandler extends CustomizationHandler {
    @Override
    public void handle(CustomizationRequest request) {
        if ("SAUCE".equalsIgnoreCase(request.getRequestType())) {
            Sauce sauce = (Sauce) request.getData();
            System.out.println("Processing sauce customization: " + sauce);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        }
    }
}

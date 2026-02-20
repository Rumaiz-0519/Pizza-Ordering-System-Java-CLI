public class CrustCustomizationHandler extends CustomizationHandler {
    @Override
    public void handle(CustomizationRequest request) {
        if ("CRUST".equalsIgnoreCase(request.getRequestType())) {
            Crust crust = (Crust) request.getData();
            System.out.println("Processing crust customization: " + crust);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        }
    }
}

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MainApp {
    private static Menu menu = new Menu();
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser;
    private static OrderService orderService = new OrderService();
    private static FeedbackService feedbackService = new FeedbackService();
    private static CommandInvoker commandInvoker = new CommandInvoker();
    private static PromotionManager promotionManager = new PromotionManager();

    public static void main(String[] args) {
        System.out.println("Welcome to the Pizza Ordering System!");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your contact info: ");
        String contact = scanner.nextLine();
        currentUser = new User(1, name, contact);

        boolean running = true;
        while (running) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Create a New Pizza");
            System.out.println("2. View Menu");
            System.out.println("3. Place an Order");
            System.out.println("4. View Favorites");
            System.out.println("5. Reorder from Favorites");
            System.out.println("6. Provide Feedback");
            System.out.println("7. View Seasonal Specials and Promotions"); 
            System.out.println("8. View Top-Rated Pizzas"); 
            System.out.println("9. Exit");
            System.out.print("Choice: ");
            int choice = getIntInput();

            switch (choice) {
                case 1 -> createCustomPizza();
                case 2 -> menu.displayMenu();
                case 3 -> placeOrder();
                case 4 -> viewFavorites();
                case 5 -> reorderFavorites();
                case 6 -> provideFeedback();
                case 7 -> viewSeasonalPromotions();
                case 8 -> displayTopRatedPizzas();
                case 9 -> {
                    running = false;
                    System.out.println("Thank you for using the Pizza Ordering System!");
                    orderService.shutdownService();
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void createCustomPizza() {
        Pizza.PizzaBuilder builder = new Pizza.PizzaBuilder();
        System.out.println("---- Create a Custom Pizza ----");

        
        System.out.println("Select Crust:");
        for (Crust crust : Crust.values()) {
            System.out.println((crust.ordinal() + 1) + ". " + crust);
        }
        System.out.print("Choice: ");
        int crustChoice = getIntInput();
        Crust selectedCrust = (crustChoice >= 1 && crustChoice <= Crust.values().length) ? Crust.values()[crustChoice - 1] : Crust.THIN;
        builder.setCrust(selectedCrust);
        processCustomization(new CustomizationRequest("CRUST", selectedCrust));

        
        System.out.println("Select Sauce:");
        for (Sauce sauce : Sauce.values()) {
            System.out.println((sauce.ordinal() + 1) + ". " + sauce);
        }
        System.out.print("Choice: ");
        int sauceChoice = getIntInput();
        Sauce selectedSauce = (sauceChoice >= 1 && sauceChoice <= Sauce.values().length) ? Sauce.values()[sauceChoice - 1] : Sauce.TOMATO;
        builder.setSauce(selectedSauce);
        processCustomization(new CustomizationRequest("SAUCE", selectedSauce));

        
        System.out.println("Select Cheese:");
        for (Cheese cheese : Cheese.values()) {
            System.out.println((cheese.ordinal() + 1) + ". " + cheese);
        }
        System.out.print("Choice: ");
        int cheeseChoice = getIntInput();
        Cheese selectedCheese = (cheeseChoice >= 1 && cheeseChoice <= Cheese.values().length) ? Cheese.values()[cheeseChoice - 1] : Cheese.MOZZARELLA;
        builder.setCheese(selectedCheese);
        processCustomization(new CustomizationRequest("CHEESE", selectedCheese));

        
        boolean addingToppings = true;
        while (addingToppings) {
            System.out.println("Select Toppings (enter 0 to finish):");
            for (Topping topping : Topping.values()) {
                System.out.println((topping.ordinal() + 1) + ". " + topping);
            }
            System.out.print("Choice: ");
            int toppingChoice = getIntInput();
            if (toppingChoice == 0) {
                addingToppings = false;
                break;
            }
            Topping selectedTopping = (toppingChoice >= 1 && toppingChoice <= Topping.values().length) ? Topping.values()[toppingChoice - 1] : null;
            if (selectedTopping != null) {
                builder.addTopping(selectedTopping);
                processCustomization(new CustomizationRequest("TOPPING", selectedTopping));
            } else {
                System.out.println("Invalid topping selection.");
            }
        }

        
        System.out.print("Enter a name for your custom pizza: ");
        String pizzaName = scanner.nextLine();
        builder.setName(pizzaName);

        Pizza customPizza = builder.build();
        System.out.println("Custom Pizza Created: " + customPizza);

        
        System.out.print("Would you like to add this pizza to your favorites? (y/n): ");
        String favChoice = scanner.nextLine();
        if (favChoice.equalsIgnoreCase("y")) {
            currentUser.addFavoritePizza(customPizza);
            System.out.println("Pizza added to favorites.");
        }

        
        System.out.print("Would you like to add this pizza to the menu? (y/n): ");
        String menuChoice = scanner.nextLine();
        if (menuChoice.equalsIgnoreCase("y")) {
            menu.addPizza(customPizza);
            System.out.println("Pizza added to the menu.");
        }
    }

    private static void processCustomization(CustomizationRequest request) {
        CustomizationHandler crustHandler = new CrustCustomizationHandler();
        CustomizationHandler sauceHandler = new SauceCustomizationHandler();
        CustomizationHandler cheeseHandler = new CheeseCustomizationHandler();
        CustomizationHandler toppingsHandler = new ToppingsCustomizationHandler();

        crustHandler.setNextHandler(sauceHandler);
        sauceHandler.setNextHandler(cheeseHandler);
        cheeseHandler.setNextHandler(toppingsHandler);

        crustHandler.handle(request);
    }

    private static void placeOrder() {
        Order order = new Order(currentUser, orderService.getScheduler());
        order.registerObserver(new UserNotification(currentUser.getName()));

        boolean ordering = true;
        while (ordering) {
            menu.displayMenu();
            System.out.print("Enter the number of the pizza to add to your order (or '0' to finish): ");
            int pizzaNumber = getIntInput();
            if (pizzaNumber == 0) {
                ordering = false;
                break;
            }
            Pizza selectedPizza = menu.getPizzaByNumber(pizzaNumber);
            if (selectedPizza != null) {
                order.addPizza(selectedPizza);
                System.out.println(selectedPizza.getName() + " added to your order.");
            } else {
                System.out.println("Pizza not found. Please try again.");
            }
        }

        if (order.getOrderedPizzas().isEmpty()) {
            System.out.println("No pizzas ordered. Returning to main menu.");
            return;
        }
        System.out.println("Choose an option:");
        System.out.println("1. Pickup");
        System.out.println("2. Delivery");
        System.out.print("Choice: ");
        int deliveryChoice = getIntInput();
        boolean isDelivery = false;
        if (deliveryChoice == 2) {
            isDelivery = true;
            System.out.print("Enter your delivery address: ");
            String address = scanner.nextLine();
            System.out.println("Calculating delivery estimate...");
            System.out.println("Estimated delivery time: 30 minutes.");
        }

        System.out.print("Do you have a promotion code? (y/n): ");
        String promoChoice = scanner.nextLine();
        double finalPrice = order.getTotalPrice();
        if (promoChoice.equalsIgnoreCase("y")) {
            System.out.print("Enter promotion code: ");
            String promoCode = scanner.nextLine();
            Promotion promo = promotionManager.getActivePromotion(promoCode);
            if (promo != null) {
                finalPrice = promo.applyDiscount(order.getTotalPrice());
                System.out.println("Promotion applied: " + promo.getDescription() + ". New total: LKR " + String.format("%.2f", finalPrice));
            } else {
                System.out.println("Invalid or expired promotion code.");
            }
        }

        double loyaltyDiscount = 0.0;
        if (currentUser.getLoyaltyPoints() > 0) {
            System.out.println("You have " + currentUser.getLoyaltyPoints() + " loyalty points.");
            System.out.print("Would you like to redeem them for a discount? (y/n): ");
            String redeemChoice = scanner.nextLine();
            if (redeemChoice.equalsIgnoreCase("y")) {
                System.out.print("Enter number of points to redeem: ");
                int pointsToRedeem = getIntInput();
                if (pointsToRedeem > currentUser.getLoyaltyPoints()) {
                    System.out.println("You don't have enough loyalty points.");
                } else if (pointsToRedeem <= 0) {
                    System.out.println("Invalid number of points.");
                } else {
                    loyaltyDiscount = currentUser.applyLoyaltyDiscount(finalPrice, pointsToRedeem);
                    System.out.println("Loyalty discount applied: -LKR " + String.format("%.2f", loyaltyDiscount));
                    finalPrice -= loyaltyDiscount;
                }
            }
        }

        PaymentStrategy paymentStrategy;
        System.out.println("Select Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. Digital Wallet");
        System.out.print("Choice: ");
        int paymentChoice = getIntInput();
        switch (paymentChoice) {
            case 1 -> {
                System.out.print("Enter Card Number: ");
                String cardNumber = scanner.nextLine();
                System.out.print("Enter Card Holder Name: ");
                String cardHolder = scanner.nextLine();
                System.out.print("Enter CVV: ");
                String cvv = scanner.nextLine();
                paymentStrategy = new CreditCardPayment(cardNumber, cardHolder, cvv);
            }
            case 2 -> {
                System.out.print("Enter Digital Wallet ID: ");
                String walletId = scanner.nextLine();
                paymentStrategy = new DigitalWalletPayment(walletId);
            }
            default -> {
                System.out.println("Invalid payment method. Defaulting to Credit Card.");
                paymentStrategy = new CreditCardPayment("0000-0000-0000-0000", "Default User", "000");
            }
        }
        paymentStrategy.pay(finalPrice);

        enhanceOrderWithDecorators(order, finalPrice);

        int earnedPoints = (int) (finalPrice / 300); 
        currentUser.addLoyaltyPoints(earnedPoints);
        System.out.println("You earned " + earnedPoints + " loyalty points.");

        commandInvoker.addCommand(new PlaceOrderCommand(orderService, order));
        commandInvoker.executeCommands();

        try {
            order.awaitCompletion();
        } catch (InterruptedException e) {
            System.out.println("Order processing was interrupted.");
            Thread.currentThread().interrupt();
        }
    }

    private static void enhanceOrderWithDecorators(Order order, double finalPrice) {
        OrderComponent orderComponent = new ConcreteOrder(order);

        System.out.print("Would you like to add an extra topping? (y/n): ");
        String extraToppingChoice = scanner.nextLine();
        if (extraToppingChoice.equalsIgnoreCase("y")) {
            System.out.println("Select an extra topping:");
            for (Topping topping : Topping.values()) {
                System.out.println((topping.ordinal() + 1) + ". " + topping);
            }
            System.out.print("Choice: ");
            int toppingChoice = getIntInput();
            if (toppingChoice >= 1 && toppingChoice <= Topping.values().length) {
                Topping selectedTopping = Topping.values()[toppingChoice - 1];
                orderComponent = new ExtraToppingsDecorator(orderComponent, selectedTopping);
                System.out.println("Added Extra Topping: " + selectedTopping);
            } else {
                System.out.println("Invalid topping choice.");
            }
        }

        System.out.print("Would you like to add special packaging? (y/n): ");
        String packagingChoice = scanner.nextLine();
        if (packagingChoice.equalsIgnoreCase("y")) {
            orderComponent = new SpecialPackagingDecorator(orderComponent);
            System.out.println("Added Special Packaging.");
        }

        System.out.println("Enhanced Order Description: " + orderComponent.getDescription());
        System.out.println("Enhanced Order Total Cost: LKR " + String.format("%.2f", orderComponent.getCost()));
    }

    private static void viewFavorites() {
        List<Pizza> favorites = currentUser.getFavoritePizzas();
        if (favorites.isEmpty()) {
            System.out.println("No favorite pizzas saved.");
            return;
        }
        System.out.println("---- Favorite Pizzas ----");
        for (Pizza pizza : favorites) {
            System.out.println(pizza);
        }
        System.out.println("-------------------------");
    }

    private static void reorderFavorites() {
        List<Pizza> favorites = currentUser.getFavoritePizzas();
        if (favorites.isEmpty()) {
            System.out.println("No favorite pizzas to reorder.");
            return;
        }
        System.out.println("Select a favorite pizza to reorder:");
        for (int i = 0; i < favorites.size(); i++) {
            System.out.println((i + 1) + ". " + favorites.get(i));
        }
        System.out.print("Choice: ");
        int choice = getIntInput();
        if (choice >= 1 && choice <= favorites.size()) {
            Pizza selectedPizza = favorites.get(choice - 1);
            Order order = new Order(currentUser, orderService.getScheduler());
            order.addPizza(selectedPizza);
            order.registerObserver(new UserNotification(currentUser.getName()));
            System.out.println("Reordered: " + selectedPizza.getName());

            enhanceOrderWithDecorators(order, selectedPizza.calculatePrice());

            int earnedPoints = (int) (selectedPizza.calculatePrice() / 300); 
            currentUser.addLoyaltyPoints(earnedPoints);
            System.out.println("You earned " + earnedPoints + " loyalty points.");

            commandInvoker.addCommand(new PlaceOrderCommand(orderService, order));
            commandInvoker.executeCommands();

            
            try {
                order.awaitCompletion();
            } catch (InterruptedException e) {
                System.out.println("Order processing was interrupted.");
                Thread.currentThread().interrupt();
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private static void provideFeedback() {
        System.out.print("Enter Order ID to provide feedback: ");
        int orderId = getIntInput();
        System.out.print("Enter rating (1-5): ");
        int rating = getIntInput();
        if (rating < 1 || rating > 5) {
            System.out.println("Invalid rating. Please enter a value between 1 and 5.");
            return;
        }
        System.out.print("Enter comments: ");
        String comments = scanner.nextLine();

        Feedback feedback = new Feedback(orderId, rating, comments);
        commandInvoker.addCommand(new ProvideFeedbackCommand(feedbackService, feedback));
        commandInvoker.executeCommands();
    }

    private static void viewSeasonalPromotions() {
        List<Promotion> activePromos = promotionManager.getAllActivePromotions();
        if (activePromos.isEmpty()) {
            System.out.println("No active seasonal promotions at the moment.");
            return;
        }
        System.out.println("---- Active Seasonal Promotions ----");
        for (Promotion promo : activePromos) {
            System.out.println("Code: " + promo.getCode());
            System.out.println("Description: " + promo.getDescription());
            System.out.println("Discount: " + promo.getDiscountPercentage() + "%");
            System.out.println("Valid From: " + promo.getStartDate());
            System.out.println("To: " + promo.getEndDate());
            System.out.println(); 
        }
        System.out.println("-------------------------------------");
    }

    private static void displayTopRatedPizzas() {
        Map<Pizza, Double> ratings = feedbackService.getAverageRatings(orderService);
        if (ratings.isEmpty()) {
            System.out.println("No feedback available to display top-rated pizzas.");
            return;
        }
        List<Map.Entry<Pizza, Double>> sortedPizzas = feedbackService.sortPizzasByRatingDescending(ratings);

        System.out.println("---- Top-Rated Pizzas ----");
        int count = 0;
        for (Map.Entry<Pizza, Double> entry : sortedPizzas) {
            if (count >= 5) break; 
            System.out.println((count + 1) + ". " + entry.getKey() + " - Average Rating: " + String.format("%.2f", entry.getValue()));
            count++;
        }
        System.out.println("---------------------------");
    }

    private static int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }

    public static Menu getMenu() {
        return menu;
    }

    public static void setMenu(Menu menu) {
        MainApp.menu = menu;
    }

    public static Scanner getScanner() {
        return scanner;
    }

    public static void setScanner(Scanner scanner) {
        MainApp.scanner = scanner;
    }

    public static OrderService getOrderService() {
        return orderService;
    }

    public static void setOrderService(OrderService orderService) {
        MainApp.orderService = orderService;
    }

    public static FeedbackService getFeedbackService() {
        return feedbackService;
    }

    public static void setFeedbackService(FeedbackService feedbackService) {
        MainApp.feedbackService = feedbackService;
    }

    public static CommandInvoker getCommandInvoker() {
        return commandInvoker;
    }

    public static void setCommandInvoker(CommandInvoker commandInvoker) {
        MainApp.commandInvoker = commandInvoker;
    }

    public static PromotionManager getPromotionManager() {
        return promotionManager;
    }

    public static void setPromotionManager(PromotionManager promotionManager) {
        MainApp.promotionManager = promotionManager;
    }
}

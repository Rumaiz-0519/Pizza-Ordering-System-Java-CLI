public class ProvideFeedbackCommand implements Command {
    private FeedbackService feedbackService;
    private Feedback feedback;

    public ProvideFeedbackCommand(FeedbackService feedbackService, Feedback feedback) {
        this.feedbackService = feedbackService;
        this.feedback = feedback;
    }

    @Override
    public void execute() {
        feedbackService.submitFeedback(feedback);
    }

    public FeedbackService getFeedbackService() {
        return feedbackService;
    }

    public void setFeedbackService(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    public Feedback getFeedback() {
        return feedback;
    }

    public void setFeedback(Feedback feedback) {
        this.feedback = feedback;
    }
}

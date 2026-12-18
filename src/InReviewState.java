public class InReviewState implements DocumentState {
    private final Document document;

    public InReviewState(Document document) {
        this.document = document;
    }

    @Override
    public void edit(String content) {
        throw new IllegalStateException();
    }

    @Override
    public void submit() {
        throw new IllegalStateException();
    }

    @Override
    public void approve() {
        document.setState(new PublishedState(document));
    }

    @Override
    public void reject() {
        document.setState(new DraftState(document));
    }

    @Override
    public void unpublish() {
        throw new IllegalStateException();
    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.IN_REVIEW;
    }
}

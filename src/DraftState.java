public class DraftState implements DocumentState {
    private final Document document;

    public DraftState(Document document) {
        this.document = document;
    }

    @Override
    public void edit(String content) {
        document.setContent(content);
    }

    @Override
    public void submit() {
        document.setState(new InReviewState(document));
    }

    @Override
    public void approve() {
        throw new IllegalStateException();
    }

    @Override
    public void reject() {
        throw new IllegalStateException();
    }

    @Override
    public void unpublish() {
        throw new IllegalStateException();
    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.DRAFT;
    }
}

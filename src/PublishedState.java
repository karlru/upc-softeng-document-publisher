public class PublishedState implements DocumentState {
    private final Document document;

    public PublishedState(Document document) {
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
        throw new IllegalStateException();
    }

    @Override
    public void reject() {
        throw new IllegalStateException();
    }

    @Override
    public void unpublish() {
        document.setState(new DraftState(document));
    }

    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.PUBLISHED;
    }
}

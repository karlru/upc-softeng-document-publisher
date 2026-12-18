public class Document {
    private String title;
    private String content;
    private DocumentState state;

    public Document(String title, String content) {
        this.title = title;
        this.content = content;
        this.state = new DraftState(this);
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    void setContent(String content) {
        this.content = content;
    }

    void setState(DocumentState state) {
        this.state = state;
    }

    public void edit(String content) {
        state.edit(content);
    }

    public void submit() {
        state.submit();
    }

    public void approve() {
        state.approve();
    }

    public void reject() {
        state.reject();
    }

    public void unpublish() {
        state.unpublish();
    }

    public DocumentStatus getStatus() {
        return state.getStatus();
    }
}

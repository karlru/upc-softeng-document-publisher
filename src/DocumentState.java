public interface DocumentState {
    void edit(String content);

    void submit();

    void approve();

    void reject();

    void unpublish();

    DocumentStatus getStatus();
}

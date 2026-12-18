import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DocumentTest {
    private static final String TITLE = "Very important document";
    private static final String ORIGINAL = "This must be published!";
    private static final String UPDATED = "Publish this right away!";

    private Document newDocument() {
        return new Document(TITLE, ORIGINAL);
    }

    private Document inReviewDocument() {
        Document document = newDocument();
        document.submit();
        return document;
    }

    private Document publishedDocument() {
        Document document = inReviewDocument();
        document.approve();
        return document;
    }

    // Helper assert to make sure the document has kept the original title and content
    private void assertUnchanged(Document document, DocumentStatus status) {
        assertEquals(status, document.getStatus());
        assertEquals(TITLE, document.getTitle());
        assertEquals(ORIGINAL, document.getContent());
    }

    @Test
    void newDocumentStartsInDraft() {
        Document document = newDocument();
        assertEquals(DocumentStatus.DRAFT, document.getStatus());
        assertEquals(TITLE, document.getTitle());
        assertEquals(ORIGINAL, document.getContent());
    }

    @Test
    void draftEditUpdatesContentAndKeepsStatus() {
        Document document = newDocument();

        document.edit(UPDATED);

        assertEquals(DocumentStatus.DRAFT, document.getStatus());
        assertEquals(TITLE, document.getTitle());
        assertEquals(UPDATED, document.getContent());
    }

    @Test
    void draftSubmitMovesToInReview() {
        Document document = newDocument();

        document.submit();

        assertEquals(DocumentStatus.IN_REVIEW, document.getStatus());
        assertEquals(TITLE, document.getTitle());
        assertEquals(ORIGINAL, document.getContent());
    }

    @Test
    void draftApproveThrowsAndLeavesDocumentUnchanged() {
        Document document = newDocument();

        assertThrows(IllegalStateException.class, document::approve);
        assertUnchanged(document, DocumentStatus.DRAFT);
    }

    @Test
    void draftRejectThrowsExceptionAndLeavesDocumentUnchanged() {
        Document document = newDocument();

        assertThrows(IllegalStateException.class, document::reject);
        assertUnchanged(document, DocumentStatus.DRAFT);
    }

    @Test
    void draftUnpublishThrowsExceptionAndLeavesDocumentUnchanged() {
        Document document = newDocument();

        assertThrows(IllegalStateException.class, document::unpublish);
        assertUnchanged(document, DocumentStatus.DRAFT);
    }

    @Test
    void inReviewApproveMovesToPublished() {
        Document document = inReviewDocument();

        document.approve();

        assertEquals(DocumentStatus.PUBLISHED, document.getStatus());
        assertEquals(TITLE, document.getTitle());
        assertEquals(ORIGINAL, document.getContent());
    }

    @Test
    void inReviewRejectMovesToDraft() {
        Document document = inReviewDocument();

        document.reject();

        assertEquals(DocumentStatus.DRAFT, document.getStatus());
        assertEquals(TITLE, document.getTitle());
        assertEquals(ORIGINAL, document.getContent());
    }

    @Test
    void inReviewEditThrowsExceptionAndLeavesDocumentUnchanged() {
        Document document = inReviewDocument();

        assertThrows(IllegalStateException.class, () -> document.edit(UPDATED));
        assertUnchanged(document, DocumentStatus.IN_REVIEW);
    }

    @Test
    void inReviewSubmitThrowsExceptionAndLeavesDocumentUnchanged() {
        Document document = inReviewDocument();

        assertThrows(IllegalStateException.class, document::submit);
        assertUnchanged(document, DocumentStatus.IN_REVIEW);
    }

    @Test
    void inReviewUnpublishThrowsExceptionAndLeavesDocumentUnchanged() {
        Document document = inReviewDocument();

        assertThrows(IllegalStateException.class, document::unpublish);
        assertUnchanged(document, DocumentStatus.IN_REVIEW);
    }

    @Test
    void publishedUnpublishMovesToDraft() {
        Document document = publishedDocument();

        document.unpublish();

        assertEquals(DocumentStatus.DRAFT, document.getStatus());
        assertEquals(TITLE, document.getTitle());
        assertEquals(ORIGINAL, document.getContent());
    }

    @Test
    void publishedEditThrowsExceptionExceptionAndLeavesDocumentUnchanged() {
        Document document = publishedDocument();

        assertThrows(IllegalStateException.class, () -> document.edit(UPDATED));
        assertUnchanged(document, DocumentStatus.PUBLISHED);
    }

    @Test
    void publishedSubmitThrowsExceptionAndLeavesDocumentUnchanged() {
        Document document = publishedDocument();

        assertThrows(IllegalStateException.class, document::submit);
        assertUnchanged(document, DocumentStatus.PUBLISHED);
    }

    @Test
    void publishedApproveThrowsExceptionAndLeavesDocumentUnchanged() {
        Document document = publishedDocument();

        assertThrows(IllegalStateException.class, document::approve);
        assertUnchanged(document, DocumentStatus.PUBLISHED);
    }

    @Test
    void publishedRejectThrowsExceptionAndLeavesDocumentUnchanged() {
        Document document = publishedDocument();

        assertThrows(IllegalStateException.class, document::reject);
        assertUnchanged(document, DocumentStatus.PUBLISHED);
    }

    @Test
    void completePublishingCycleWithRejectionAndResubmission() {
        Document document = newDocument();
        assertEquals(DocumentStatus.DRAFT, document.getStatus());

        document.submit();
        assertEquals(DocumentStatus.IN_REVIEW, document.getStatus());

        document.reject();
        assertEquals(DocumentStatus.DRAFT, document.getStatus());

        document.edit(UPDATED);
        assertEquals(DocumentStatus.DRAFT, document.getStatus());
        assertEquals(UPDATED, document.getContent());

        document.submit();
        assertEquals(DocumentStatus.IN_REVIEW, document.getStatus());

        document.approve();
        assertEquals(DocumentStatus.PUBLISHED, document.getStatus());

        document.unpublish();
        assertEquals(DocumentStatus.DRAFT, document.getStatus());
        assertEquals(UPDATED, document.getContent());
    }

    @Test
    void twoIndependentDocumentsInDifferentStates() {
        Document draft = newDocument();
        Document published = publishedDocument();

        assertEquals(DocumentStatus.DRAFT, draft.getStatus());
        assertEquals(DocumentStatus.PUBLISHED, published.getStatus());

        draft.edit(UPDATED);

        assertEquals(DocumentStatus.DRAFT, draft.getStatus());
        assertEquals(UPDATED, draft.getContent());
        assertEquals(DocumentStatus.PUBLISHED, published.getStatus());
        assertEquals(ORIGINAL, published.getContent());

        assertThrows(IllegalStateException.class, () -> published.edit("Test"));
        assertEquals(DocumentStatus.PUBLISHED, published.getStatus());
        assertEquals(ORIGINAL, published.getContent());
        assertEquals(DocumentStatus.DRAFT, draft.getStatus());
        assertEquals(UPDATED, draft.getContent());
    }
}

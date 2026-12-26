package calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static status.ReviewStatus.*;

public class ReviewStatusTest {

    // ENUM TESTS

    @Test
    @DisplayName("rascunho pode ser enviado para avaliação")
    void shouldAllowDraftToBeSubmitted(){
        boolean result = DRAFT.canTransitionTo(SUBMITTED);
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("rascunho não pode ser enviado para publicado")
    void shouldNotAllowDraftToBePublished(){
        boolean result = DRAFT.canTransitionTo(PUBLISHED);
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("submetido pode ser enviado para rejeitado")
    void shouldAllowSubmittedToRejected(){
        boolean resultRejected = SUBMITTED.canTransitionTo(REJECTED);
        assertThat(resultRejected).isTrue();
    }

    @Test
    @DisplayName("submetido pode ser enviado para publicado")
    void shouldAllowSubmittedToPublished(){
        boolean resultToPublished = SUBMITTED.canTransitionTo(PUBLISHED);
        assertThat(resultToPublished).isTrue();
    }


    @Test
    @DisplayName("submetido pode ser enviado para requerer mudanças")
    void shouldAllowSubmittedToHaveChangesRequested(){
        boolean resultToChangesRequested = SUBMITTED.canTransitionTo(CHANGES_REQUESTED);
        assertThat(resultToChangesRequested).isTrue();
    }


    @Test
    @DisplayName("publicado pode ser enviado para retirado")
    void shouldAllowPublishedCanToUnpublished(){
        boolean result = PUBLISHED.canTransitionTo(UNPUBLISHED);
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("requer mudanças podem ser enviado para submetido")
    void shouldAllowChangesRequestedToBeResubmitted(){
        boolean result = CHANGES_REQUESTED.canTransitionTo(SUBMITTED);
        assertThat(result).isTrue();
    }


    @Test
    @DisplayName("rejeitado não pode ser submetido")
    void shouldNotAllowRejectedToBeSubmitted(){
        boolean result = REJECTED.canTransitionTo(SUBMITTED);
        assertThat(result).isFalse();
    }


    @Test
    @DisplayName("rascunho não pode ser enviado direto para mudanças requeridas")
    void shouldNotAllowDraftToBeChangesRequested(){
        boolean result = DRAFT.canTransitionTo(CHANGES_REQUESTED);
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("rascunho não pode ser enviado para rascunho")
    void shouldNotAllowDraftToBeDraft(){
        boolean result = DRAFT.canTransitionTo(DRAFT);
        assertThat(result).isFalse();
    }

}

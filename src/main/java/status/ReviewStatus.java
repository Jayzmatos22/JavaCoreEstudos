package status;

// enum status para testes
public enum ReviewStatus {
    DRAFT,
    SUBMITTED,
    CHANGES_REQUESTED,
    PUBLISHED,
    REJECTED,
    UNPUBLISHED;

    // transições válidas
    public boolean canTransitionTo(ReviewStatus target){
        return switch (this){
            case DRAFT -> target == SUBMITTED;
            case SUBMITTED ->  target == PUBLISHED || target == CHANGES_REQUESTED || target == REJECTED;
            case CHANGES_REQUESTED -> target == SUBMITTED;
            case PUBLISHED ->  target == UNPUBLISHED;
            default -> false;

        };
    }
}

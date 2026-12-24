package anthos.samples.bankofanthos.ledgerwriter.risk;

/** Immutable result of the server-side transfer risk policy. */
public record TransferRiskAssessment(String level, int score, String reason) {
    public boolean requiresReview() {
        return "HIGH".equals(level) || score >= 70;
    }
}

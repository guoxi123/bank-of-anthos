package anthos.samples.bankofanthos.ledgerwriter.risk;

/** Initial risk check used by the transfer review endpoint. */
public final class TransferRiskPolicy {
    public String level(double amount, boolean newPayee, boolean crossBank) {
        // Amount is supplied by the frontend in dollars, while the ledger stores cents.
        int score = amount >= 100000 ? 70 : 0;
        if (newPayee) {
            score += 20;
        }
        if (crossBank) {
            score += 15;
        }
        return score >= 70 ? "HIGH" : score >= 35 ? "MEDIUM" : "LOW";
    }
}

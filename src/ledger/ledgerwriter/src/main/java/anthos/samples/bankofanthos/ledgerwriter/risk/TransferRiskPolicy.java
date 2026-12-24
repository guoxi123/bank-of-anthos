package anthos.samples.bankofanthos.ledgerwriter.risk;

import java.util.Objects;

/** Deterministic policy used before a transaction is posted to the ledger. */
public final class TransferRiskPolicy {
    private static final int HIGH_VALUE_CENTS = 10_000_000;

    public TransferRiskAssessment assess(int amountCents, boolean newPayee,
            boolean crossBank, int recentTransferCount) {
        int score = 0;
        if (amountCents >= HIGH_VALUE_CENTS) {
            score += 50;
        }
        if (newPayee) {
            score += 20;
        }
        if (crossBank) {
            score += 15;
        }
        if (recentTransferCount >= 3) {
            score += 20;
        }
        String level = score >= 70 ? "HIGH" : score >= 35 ? "MEDIUM" : "LOW";
        return new TransferRiskAssessment(level, score,
                Objects.requireNonNull("rules:amount,new-payee,cross-bank,frequency"));
    }
}

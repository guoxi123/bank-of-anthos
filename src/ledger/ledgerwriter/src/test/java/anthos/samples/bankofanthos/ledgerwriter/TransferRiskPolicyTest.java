package anthos.samples.bankofanthos.ledgerwriter;

import static org.junit.jupiter.api.Assertions.assertTrue;

import anthos.samples.bankofanthos.ledgerwriter.risk.TransferRiskPolicy;
import org.junit.jupiter.api.Test;

class TransferRiskPolicyTest {
    @Test
    void highValueNewCrossBankTransferRequiresReview() {
        var result = new TransferRiskPolicy().assess(1_000_000, true, true, 0);
        assertTrue(result.requiresReview());
    }
}

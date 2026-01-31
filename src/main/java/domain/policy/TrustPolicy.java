package domain.policy;

import com.corex.domain.TrustLevel;

public class TrustPolicy {

    public static double maxAmountFor(TrustLevel level) {
        switch (level) {
            case NEW:
                return 500;
            case VERIFIED:
                return 5_000;
            case TRUSTED:
                return 50_000;
            default:
                throw new IllegalStateException("Unexpected trust level: " + level);
        }
    }

    public static boolean isSuspicious(double amount) {
        return amount >= 10_000;
    }
}

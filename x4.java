package io.adjoe.core.net;

import io.adjoe.sdk.custom.PlaytimeCPAConfig;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseRewardConfig;
import io.adjoe.sdk.internal.TimedRewardMultiplierConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x4 {
    public final TimedRewardMultiplierConfig a;
    public final PlaytimeInAppPurchaseRewardConfig b;
    public final Integer c;
    public final PlaytimeCPAConfig d;

    public x4(TimedRewardMultiplierConfig timedRewardMultiplierConfig, PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfig, Integer num, PlaytimeCPAConfig playtimeCPAConfig) {
        this.a = timedRewardMultiplierConfig;
        this.b = playtimeInAppPurchaseRewardConfig;
        this.c = num;
        this.d = playtimeCPAConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        return Intrinsics.b(this.a, x4Var.a) && Intrinsics.b(this.b, x4Var.b) && Intrinsics.b(this.c, x4Var.c) && Intrinsics.b(this.d, x4Var.d);
    }

    public final int hashCode() {
        TimedRewardMultiplierConfig timedRewardMultiplierConfig = this.a;
        int iHashCode = (timedRewardMultiplierConfig == null ? 0 : timedRewardMultiplierConfig.hashCode()) * 31;
        PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfig = this.b;
        int iHashCode2 = (iHashCode + (playtimeInAppPurchaseRewardConfig == null ? 0 : playtimeInAppPurchaseRewardConfig.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        PlaytimeCPAConfig playtimeCPAConfig = this.d;
        return iHashCode3 + (playtimeCPAConfig != null ? playtimeCPAConfig.hashCode() : 0);
    }

    public final String toString() {
        return "EventConfigs(timedRewardMultiplierConfig=" + this.a + ", inAppPurchaseRewardConfig=" + this.b + ", secondsToNextLevel=" + this.c + ", cpaConfig=" + this.d + ')';
    }
}

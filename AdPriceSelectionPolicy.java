package com.cms.ad.sdk.cache;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002¨\u0006\u000e"}, d2 = {"Lcom/cms/ad/sdk/cache/AdPriceSelectionPolicy;", "", "<init>", "()V", "selectIndex", "", "candidates", "", "Lcom/cms/ad/sdk/cache/AdPriceSnapshot;", "(Ljava/util/List;)Ljava/lang/Integer;", "isBetter", "", "candidate", "current", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdPriceSelectionPolicy {

    @NotNull
    public static final AdPriceSelectionPolicy INSTANCE = new AdPriceSelectionPolicy();

    private AdPriceSelectionPolicy() {
    }

    private final boolean isBetter(AdPriceSnapshot candidate, AdPriceSnapshot current) {
        if (candidate.getBidPrice() != current.getBidPrice()) {
            return candidate.getBidPrice() > current.getBidPrice();
        }
        if (candidate.getStrategyAd() != current.getStrategyAd()) {
            return candidate.getStrategyAd();
        }
        return candidate.getStrategyAd() && candidate.getCreatedTime() < current.getCreatedTime();
    }

    @Nullable
    public final Integer selectIndex(@NotNull List<AdPriceSnapshot> candidates) {
        candidates.getClass();
        AdPriceSnapshot adPriceSnapshot = null;
        for (AdPriceSnapshot adPriceSnapshot2 : candidates) {
            if (adPriceSnapshot == null || INSTANCE.isBetter(adPriceSnapshot2, adPriceSnapshot)) {
                adPriceSnapshot = adPriceSnapshot2;
            }
        }
        if (adPriceSnapshot != null) {
            return Integer.valueOf(adPriceSnapshot.getIndex());
        }
        return null;
    }
}

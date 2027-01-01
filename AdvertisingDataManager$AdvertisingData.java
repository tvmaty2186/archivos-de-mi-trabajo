package io.bidmachine;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class AdvertisingDataManager$AdvertisingData {

    @Nullable
    private final String id;
    private final boolean limitAdTrackingEnabled;

    public AdvertisingDataManager$AdvertisingData(@Nullable String str, boolean z) {
        this.id = str;
        this.limitAdTrackingEnabled = z;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    public boolean isLimitAdTrackingEnabled() {
        return this.limitAdTrackingEnabled;
    }
}

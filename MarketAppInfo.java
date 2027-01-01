package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MarketAppInfo {
    @NonNull
    public static MarketAppInfo create(int i2, @NonNull String str) {
        return new AutoValue_MarketAppInfo(i2, str);
    }

    public abstract int appVersion();

    @NonNull
    public abstract String packageName();
}

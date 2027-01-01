package com.google.ads.interactivemedia.v3.api.signals;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class SecureSignals {
    private final String zza;

    private SecureSignals(String str) {
        this.zza = str;
    }

    @NonNull
    public static SecureSignals create(@NonNull String str) {
        return new SecureSignals(str);
    }

    @NonNull
    public String getSecureSignal() {
        return this.zza;
    }
}

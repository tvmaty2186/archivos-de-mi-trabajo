package com.google.ads.interactivemedia.v3.impl;

import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import defpackage.ij6;
import defpackage.k5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzj implements AdErrorEvent {
    private final AdError zza;

    @Nullable
    private final Object zzb;

    public zzj(AdError adError) {
        this.zza = adError;
        this.zzb = null;
    }

    public static String zza(String str, String str2) {
        return (str2 == null || str2.length() == 0) ? str : ij6.q(new StringBuilder(k5c.d(12, str) + str2.length()), str, " Caused by: ", str2);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public final AdError getError() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public final Object getUserRequestContext() {
        return this.zzb;
    }

    public final String toString() {
        return "AdErrorEvent: [error=" + this.zza + "]";
    }

    public zzj(AdError adError, Object obj) {
        this.zza = adError;
        this.zzb = obj;
    }
}

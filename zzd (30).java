package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzpg;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class zzd implements zzpg {
    static final /* synthetic */ zzd zza = new zzd();

    private /* synthetic */ zzd() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpg
    public final /* synthetic */ Object apply(Object obj) {
        zzfc.zzb("Failed to get native volume: ".concat(String.valueOf(((Throwable) obj).getMessage())));
        return Double.valueOf(0.0d);
    }
}

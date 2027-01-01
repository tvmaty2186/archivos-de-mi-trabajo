package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zztp;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaq implements zztp {
    public zzaq(zzas zzasVar) {
        Objects.requireNonNull(zzasVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztp
    public final void zza(Throwable th) {
        zzfc.zzc("RegisterSourceAsync failure", th);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztp
    public final void zzb(Object obj) {
        zzfc.zza("RegisterSourceAsync success");
    }
}

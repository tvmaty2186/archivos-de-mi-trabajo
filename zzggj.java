package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzggj implements zzipo {
    final /* synthetic */ zzggk zza;

    public zzggj(zzggk zzggkVar) {
        Objects.requireNonNull(zzggkVar);
        this.zza = zzggkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzggk zzggkVar = this.zza;
        return new zzggp(zzggkVar.zzb(), zzggkVar.zzc(), null);
    }
}

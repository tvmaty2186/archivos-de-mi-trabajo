package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgyb extends zzgye {
    final /* synthetic */ zzgyi zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgyb(zzgyi zzgyiVar) {
        super(zzgyiVar, null);
        Objects.requireNonNull(zzgyiVar);
        this.zza = zzgyiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgye
    public final /* bridge */ /* synthetic */ Object zza(int i2) {
        return new zzgyg(this.zza, i2);
    }
}

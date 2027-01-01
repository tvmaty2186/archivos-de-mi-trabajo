package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhao extends zzhan {
    final /* synthetic */ zzhap zza;

    public zzhao(zzhap zzhapVar, int i2) {
        Objects.requireNonNull(zzhapVar);
        this.zza = zzhapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhan
    public final zzgzw zza() {
        return new zzhar(this.zza.zza(), new zzham(2));
    }
}

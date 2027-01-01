package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbzr extends zzboj {
    final /* synthetic */ zzbzs zza;

    public /* synthetic */ zzbzr(zzbzs zzbzsVar, byte[] bArr) {
        Objects.requireNonNull(zzbzsVar);
        this.zza = zzbzsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final void zze(zzbnx zzbnxVar) {
        zzbzs zzbzsVar = this.zza;
        zzbzsVar.zzd().onCustomFormatAdLoaded(zzbzsVar.zzc(zzbnxVar));
    }
}

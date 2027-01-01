package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbpb extends zzbog {
    final /* synthetic */ zzbpd zza;

    public /* synthetic */ zzbpb(zzbpd zzbpdVar, byte[] bArr) {
        Objects.requireNonNull(zzbpdVar);
        this.zza = zzbpdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzboh
    public final void zze(zzbnx zzbnxVar, String str) {
        zzbpd zzbpdVar = this.zza;
        if (zzbpdVar.zzd() == null) {
            return;
        }
        zzbpdVar.zzd().zzc(zzbpdVar.zze(zzbnxVar), str);
    }
}

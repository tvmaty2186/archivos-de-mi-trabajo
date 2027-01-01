package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbvo implements zzchc {
    final /* synthetic */ zzcha zza;
    final /* synthetic */ zzbus zzb;

    public zzbvo(zzbvq zzbvqVar, zzcha zzchaVar, zzbus zzbusVar) {
        this.zza = zzchaVar;
        this.zzb = zzbusVar;
        Objects.requireNonNull(zzbvqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise rejected");
        this.zza.zzd(new zzbvb("Unable to obtain a JavascriptEngine."));
        this.zzb.zza();
    }
}

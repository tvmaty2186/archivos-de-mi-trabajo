package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcjw extends com.google.android.gms.ads.internal.util.zzb {
    final zzcir zza;
    final zzcke zzb;
    private final String zzc;
    private final String[] zzd;

    public zzcjw(zzcir zzcirVar, zzcke zzckeVar, String str, String[] strArr) {
        this.zza = zzcirVar;
        this.zzb = zzckeVar;
        this.zzc = str;
        this.zzd = strArr;
        com.google.android.gms.ads.internal.zzt.zzB().zzc(this);
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        try {
            this.zzb.zzf(this.zzc, this.zzd);
        } finally {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcju(this));
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final zu5 zzb() {
        return (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcP)).booleanValue() && (this.zzb instanceof zzckn)) ? zzcgv.zzf.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzcjv
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zze();
            }
        }) : super.zzb();
    }

    public final String zzd() {
        return this.zzc;
    }

    public final /* synthetic */ Boolean zze() {
        return Boolean.valueOf(this.zzb.zzg(this.zzc, this.zzd, this));
    }
}

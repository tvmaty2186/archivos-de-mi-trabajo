package com.google.android.gms.internal.ads;

import defpackage.k5c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdub implements zzhed {
    final /* synthetic */ zzcha zza;

    public zzdub(zzdun zzdunVar, zzcha zzchaVar) {
        this.zza = zzchaVar;
        Objects.requireNonNull(zzdunVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to load media data due to video view load failure.");
        this.zza.zzd(th);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcly zzclyVar = (zzcly) obj;
        final zzcha zzchaVar = this.zza;
        if (zzclyVar == null) {
            zzchaVar.zzd(new zzeqs(1, "Missing webview from video view future."));
        } else {
            zzclyVar.zzab("/video", new zzcjq(new zzcjp() { // from class: com.google.android.gms.internal.ads.zzdua
                @Override // com.google.android.gms.internal.ads.zzcjp
                public final /* synthetic */ void zza(String str) {
                    zzchaVar.zzc(k5c.f("mediaUrl", str));
                }
            }));
            zzclyVar.zzI();
        }
    }
}

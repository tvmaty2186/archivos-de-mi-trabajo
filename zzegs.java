package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzegs implements zzhed {
    final /* synthetic */ zzegv zza;

    public zzegs(zzegv zzegvVar) {
        Objects.requireNonNull(zzegvVar);
        this.zza = zzegvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue()) {
            Matcher matcher = zzegv.zzh.matcher(th.getMessage());
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                zzegv zzegvVar = this.zza;
                zzegvVar.zzc().zzc(Integer.parseInt(strGroup));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfmb zzfmbVar = (zzfmb) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue()) {
            zzegv zzegvVar = this.zza;
            zzflt zzfltVar = zzfmbVar.zzb.zzb;
            zzegvVar.zzc().zzc(zzfltVar.zzf);
            zzegvVar.zzc().zze(zzfltVar.zzg);
        }
    }
}

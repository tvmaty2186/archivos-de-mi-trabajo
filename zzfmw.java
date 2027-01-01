package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfmw {
    private final zzflq zza;
    private final zzflt zzb;
    private final zzftx zzc;
    private final zzftp zzd;
    private final zzfrt zze;
    private final zzcuo zzf;

    public zzfmw(zzftx zzftxVar, zzftp zzftpVar, zzflq zzflqVar, zzflt zzfltVar, zzcuo zzcuoVar, zzfrt zzfrtVar) {
        this.zza = zzflqVar;
        this.zzb = zzfltVar;
        this.zzc = zzftxVar;
        this.zzd = zzftpVar;
        this.zzf = zzcuoVar;
        this.zze = zzfrtVar;
    }

    public final void zza(List list, @Nullable zzdgr zzdgrVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzc((String) it.next(), 2, zzdgrVar);
        }
    }

    public final void zzb(List list, int i2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zzheh.zzs((((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlO)).booleanValue() && zzcuo.zzc(str)) ? this.zzf.zzb(str, com.google.android.gms.ads.internal.client.zzay.zzh()) : zzheh.zza(str), new zzfmv(this, i2), zzcgv.zza);
        }
    }

    public final void zzc(String str, int i2, @Nullable zzdgr zzdgrVar) {
        zzflq zzflqVar = this.zza;
        if (zzflqVar.zzai) {
            this.zzd.zza(str, this.zzb.zzb, i2);
            return;
        }
        this.zzc.zzb(str, zzflqVar.zzax, this.zze, zzdgrVar);
    }
}

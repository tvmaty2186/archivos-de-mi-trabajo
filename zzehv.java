package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzehv implements zzdhi {
    private final Context zza;
    private final zzcfd zzb;

    public zzehv(Context context, zzcfd zzcfdVar) {
        this.zza = context;
        this.zzb = zzcfdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(zzfmb zzfmbVar) {
        String str = zzfmbVar.zzb.zzb.zze;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzcfd zzcfdVar = this.zzb;
        Context context = this.zza;
        zzcfdVar.zzd(context, zzfmbVar.zza.zza.zzd);
        zzcfdVar.zzn(context, str);
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
    }
}

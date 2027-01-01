package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbpw implements zzhed {
    final /* synthetic */ zzcly zza;

    public zzbpw(zzcly zzclyVar) {
        this.zza = zzclyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "DefaultGmsgHandlers.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String str = (String) obj;
        zzcly zzclyVar = this.zza;
        new com.google.android.gms.ads.internal.util.zzbt(zzclyVar.getContext(), zzclyVar.zzs().afmaVersion, str, null, zzclyVar.zzC() != null ? zzclyVar.zzC().zzax : null).zzb();
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzecx implements zzhed {
    final /* synthetic */ zzedh zza;

    public zzecx(zzedh zzedhVar) {
        Objects.requireNonNull(zzedhVar);
        this.zza = zzedhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        synchronized (this) {
            zzedh zzedhVar = this.zza;
            zzedhVar.zzn(true);
            zzedhVar.zzm("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzedhVar.zzo()));
            zzedhVar.zzp().zzd(new Exception());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        final String str = (String) obj;
        synchronized (this) {
            zzedh zzedhVar = this.zza;
            zzedhVar.zzn(true);
            zzedhVar.zzm("com.google.android.gms.ads.MobileAds", true, "", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzedhVar.zzo()));
            zzedhVar.zzq().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zza.zzl(str);
                }
            });
        }
    }
}

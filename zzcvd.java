package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcvd implements zzbqs {
    final /* synthetic */ zzcvg zza;

    public zzcvd(zzcvg zzcvgVar) {
        Objects.requireNonNull(zzcvgVar);
        this.zza = zzcvgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        zzcvg zzcvgVar = this.zza;
        if (zzcvgVar.zze(map)) {
            zzcvgVar.zzf().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcvc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zza.zzg().zzl();
                }
            });
        }
    }
}

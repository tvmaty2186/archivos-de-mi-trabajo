package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzeo implements zzen {
    private final Map zza;

    public zzeo(Map map) {
        this.zza = map;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzen
    public final boolean zza(zzem zzemVar, Context context, boolean z, boolean z2) {
        String packageName = context.getApplicationContext().getPackageName();
        zzpl zzplVar = zzemVar.zzd;
        return ((zzplVar.zza() && ((List) zzplVar.zzb()).contains(packageName)) || z || !z2) ? false : true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzen
    public final boolean zzb() {
        return zzep.zzb(this.zza);
    }
}

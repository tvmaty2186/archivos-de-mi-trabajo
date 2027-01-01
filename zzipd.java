package com.google.android.gms.internal.ads;

import com.facebook.g0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzipd implements zzipf {
    private zzipo zza;

    public static void zza(zzipo zzipoVar, zzipo zzipoVar2) {
        zzipd zzipdVar = (zzipd) zzipoVar;
        if (zzipdVar.zza == null) {
            zzipdVar.zza = zzipoVar2;
        } else {
            g0.e();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final Object zzb() {
        zzipo zzipoVar = this.zza;
        if (zzipoVar != null) {
            return zzipoVar.zzb();
        }
        g0.e();
        return null;
    }
}

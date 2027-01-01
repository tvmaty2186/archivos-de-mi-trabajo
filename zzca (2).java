package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzcox;
import com.google.android.gms.internal.ads.zzipf;
import com.google.android.gms.internal.ads.zzipo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzca implements zzipf {
    private final zzipo zza;

    private zzca(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzca zza(zzipo zzipoVar) {
        return new zzca(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzbz(((zzcox) this.zza).zza());
    }
}

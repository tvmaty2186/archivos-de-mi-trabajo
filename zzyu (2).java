package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzyu extends zzys {
    private final zzxg zza;

    public zzyu(zzxg zzxgVar, zzyv zzyvVar) {
        super(zzyvVar);
        this.zza = zzxgVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzys
    public final Object zza() {
        return this.zza.zza();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzys
    public final void zzb(Object obj, zzabb zzabbVar, zzyt zzytVar) throws IllegalAccessException, IOException {
        zzytVar.zzc(zzabbVar, obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzys
    public final Object zzc(Object obj) {
        return obj;
    }
}

package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzado implements zzadv {
    private final zzadv[] zza;

    public zzado(zzadv... zzadvVarArr) {
        this.zza = zzadvVarArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadv
    public final boolean zzb(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.zza[i2].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadv
    public final zzadu zzc(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzadv zzadvVar = this.zza[i2];
            if (zzadvVar.zzb(cls)) {
                return zzadvVar.zzc(cls);
            }
        }
        zg0.v("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }
}

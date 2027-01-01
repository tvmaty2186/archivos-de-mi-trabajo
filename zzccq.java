package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzccq extends zzccs {
    private final String zza;
    private final int zzb;

    public zzccq(String str, int i2) {
        this.zza = str;
        this.zzb = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzccq)) {
            return false;
        }
        zzccq zzccqVar = (zzccq) obj;
        if (Objects.equals(this.zza, zzccqVar.zza)) {
            if (Integer.valueOf(this.zzb).equals(Integer.valueOf(zzccqVar.zzb))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcct
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcct
    public final int zzb() {
        return this.zzb;
    }
}

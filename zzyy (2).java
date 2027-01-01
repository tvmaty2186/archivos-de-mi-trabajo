package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzyy {
    public final int zza;
    public final boolean zzb;

    public zzyy(int i2, boolean z) {
        this.zza = i2;
        this.zzb = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzyy.class == obj.getClass()) {
            zzyy zzyyVar = (zzyy) obj;
            if (this.zza == zzyyVar.zza && this.zzb == zzyyVar.zzb) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza * 31) + (this.zzb ? 1 : 0);
    }
}

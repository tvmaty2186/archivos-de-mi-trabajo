package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbgz {
    final long zza;
    final String zzb;
    final int zzc;

    public zzbgz(long j, String str, int i2) {
        this.zza = j;
        this.zzb = str;
        this.zzc = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzbgz)) {
            return false;
        }
        zzbgz zzbgzVar = (zzbgz) obj;
        return zzbgzVar.zza == this.zza && zzbgzVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return (int) this.zza;
    }
}

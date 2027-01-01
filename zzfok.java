package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfok implements zzfoi {
    private final String zza;

    public zzfok(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfoi
    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof zzfok) {
            return this.zza.equals(((zzfok) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfoi
    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}

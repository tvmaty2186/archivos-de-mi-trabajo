package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgc implements zzao {
    public final int zza;

    public zzgc(int i2) {
        this.zza = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzgc) && this.zza == ((zzgc) obj).zza;
    }

    public final int hashCode() {
        return this.zza;
    }

    public final String toString() {
        int i2 = this.zza;
        return jl5.j(new StringBuilder(String.valueOf(i2).length() + 19), "Mp4AlternateGroup: ", i2);
    }
}

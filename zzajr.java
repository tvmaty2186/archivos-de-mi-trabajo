package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.k5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzajr implements zzao {
    public final long zza;

    public zzajr(long j) {
        this.zza = j;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzajr.class == obj.getClass() && this.zza == ((zzajr) obj).zza;
    }

    public final int hashCode() {
        return Long.hashCode(this.zza) + 527;
    }

    public final String toString() {
        long j = this.zza;
        return k5c.i(j, "ThumbnailMetadata: presentationTimeUs=", new StringBuilder(String.valueOf(j).length() + 38));
    }
}

package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzez {
    public static final zzez zza = new zzez(-1, -1);
    private final int zzb;
    private final int zzc;

    static {
        new zzez(0, 0);
        String str = zzfq.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public zzez(int i2, int i3) {
        boolean z = false;
        if ((i2 == -1 || i2 >= 0) && (i3 == -1 || i3 >= 0)) {
            z = true;
        }
        zzgvz.zza(z);
        this.zzb = i2;
        this.zzc = i3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzez) {
            zzez zzezVar = (zzez) obj;
            if (this.zzb == zzezVar.zzb && this.zzc == zzezVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzb;
        return this.zzc ^ ((i2 >>> 16) | (i2 << 16));
    }

    public final String toString() {
        int i2 = this.zzb;
        int length = String.valueOf(i2).length();
        int i3 = this.zzc;
        return v10.d(i2, i3, "x", new StringBuilder(length + 1 + String.valueOf(i3).length()));
    }

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzc;
    }
}

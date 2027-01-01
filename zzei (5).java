package com.google.android.gms.internal.ads;

import defpackage.k5c;
import defpackage.l2c;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzei {
    private int zza;
    private long[] zzb;

    public zzei(int i2) {
        this.zzb = new long[i2];
    }

    public final void zza(long j) {
        int i2 = this.zza;
        long[] jArr = this.zzb;
        if (i2 == jArr.length) {
            this.zzb = Arrays.copyOf(jArr, i2 + i2);
        }
        long[] jArr2 = this.zzb;
        int i3 = this.zza;
        this.zza = i3 + 1;
        jArr2[i3] = 0;
    }

    public final void zzb(long[] jArr) {
        int i2 = this.zza;
        int length = jArr.length;
        int i3 = i2 + length;
        long[] jArr2 = this.zzb;
        int length2 = jArr2.length;
        if (i3 > length2) {
            this.zzb = Arrays.copyOf(jArr2, Math.max(length2 + length2, i3));
        }
        System.arraycopy(jArr, 0, this.zzb, this.zza, length);
        this.zza = i3;
    }

    public final long zzc(int i2) {
        if (i2 >= 0 && i2 < this.zza) {
            return this.zzb[i2];
        }
        int i3 = this.zza;
        l2c.i(k5c.g(i2, i3, "Invalid index ", ", size is ", new StringBuilder(String.valueOf(i2).length() + 24 + String.valueOf(i3).length())));
        return 0L;
    }

    public final int zzd() {
        return this.zza;
    }

    public zzei() {
        this(32);
    }
}

package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhco {
    private long[] zza;
    private int zzb = 0;

    public zzhco(int i2) {
        this.zza = new long[i2];
    }

    public final zzhco zza(long j) {
        int i2 = this.zzb;
        int i3 = i2 + 1;
        long[] jArr = this.zza;
        int length = jArr.length;
        if (i3 > length) {
            int i4 = length + (length >> 1) + 1;
            if (i4 < i3) {
                int iHighestOneBit = Integer.highestOneBit(i2);
                i4 = iHighestOneBit + iHighestOneBit;
            }
            if (i4 < 0) {
                i4 = Integer.MAX_VALUE;
            }
            this.zza = Arrays.copyOf(jArr, i4);
        }
        long[] jArr2 = this.zza;
        int i5 = this.zzb;
        jArr2[i5] = j;
        this.zzb = i5 + 1;
        return this;
    }

    public final zzhcp zzb() {
        int i2 = this.zzb;
        return i2 == 0 ? zzhcp.zza : new zzhcp(this.zza, 0, i2, null);
    }
}

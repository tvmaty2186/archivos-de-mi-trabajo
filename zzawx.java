package com.google.android.gms.internal.ads;

import defpackage.k5c;
import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzawx {
    public final ArrayDeque zza = new ArrayDeque();

    public zzawx(int i2) {
    }

    public final void zza(long j, long j2, long j3) throws zzawv {
        int[] iArr = {1857962504, 67802545, 822753858, 1178641841, 1658857550, -1514359837, 393474692, 1520223205, 452867621};
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        zzawu zzawuVar = new zzawu(j, j2, j3);
        ArrayDeque arrayDeque = this.zza;
        if (arrayDeque.size() >= (k5c.B((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, i8) ^ (i9 % 452867621))) {
            throw new zzawv();
        }
        arrayDeque.push(zzawuVar);
    }

    public final zzawu zzb() throws zzaww {
        return (zzawu) Optional.ofNullable((zzawu) this.zza.peek()).orElseThrow(zzawt.zza);
    }
}

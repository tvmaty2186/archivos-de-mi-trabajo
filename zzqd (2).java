package com.google.android.gms.internal.pal;

import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqd {
    public static final zzyv zza(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new zzqc(ij6.n("Not a printable ASCII character: ", cCharAt));
            }
            bArr[i2] = (byte) cCharAt;
        }
        return zzyv.zzb(bArr);
    }
}

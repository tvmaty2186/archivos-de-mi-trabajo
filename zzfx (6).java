package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfx {
    public static boolean zza(int i2, int i3) {
        if ((i2 >> 18) == 0) {
            return i2 == 0 || Integer.bitCount(i2) == i3;
        }
        return false;
    }

    public static int zzb(int i2) {
        if (i2 == 0) {
            return -1;
        }
        return i2 << 2;
    }
}

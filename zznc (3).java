package com.google.android.gms.internal.measurement;

import com.applovin.shadow.okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zznc {
    public static /* synthetic */ void zza(byte b, byte b2, byte b3, byte b4, char[] cArr, int i2) throws zzkp {
        if (!zza(b2)) {
            if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !zza(b3) && !zza(b4)) {
                int i3 = ((b & 7) << 18) | ((b2 & Utf8.REPLACEMENT_BYTE) << 12) | ((b3 & Utf8.REPLACEMENT_BYTE) << 6) | (b4 & Utf8.REPLACEMENT_BYTE);
                cArr[i2] = (char) ((i3 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                cArr[i2 + 1] = (char) ((i3 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                return;
            }
        }
        throw zzkp.zzd();
    }

    private static boolean zza(byte b) {
        return b > -65;
    }

    public static /* synthetic */ void zza(byte b, char[] cArr, int i2) {
        cArr[i2] = (char) b;
    }

    public static /* synthetic */ void zza(byte b, byte b2, byte b3, char[] cArr, int i2) throws zzkp {
        if (!zza(b2) && ((b != -32 || b2 >= -96) && ((b != -19 || b2 < -96) && !zza(b3)))) {
            cArr[i2] = (char) (((b & 15) << 12) | ((b2 & Utf8.REPLACEMENT_BYTE) << 6) | (b3 & Utf8.REPLACEMENT_BYTE));
            return;
        }
        throw zzkp.zzd();
    }

    public static /* synthetic */ void zza(byte b, byte b2, char[] cArr, int i2) throws zzkp {
        if (b >= -62 && !zza(b2)) {
            cArr[i2] = (char) (((b & 31) << 6) | (b2 & Utf8.REPLACEMENT_BYTE));
            return;
        }
        throw zzkp.zzd();
    }
}

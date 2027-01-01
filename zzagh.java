package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagh {
    static {
        Math.log(10.0d);
    }

    public static void zza(StringBuffer stringBuffer, long j) {
        int i2 = (int) j;
        if (i2 != j) {
            stringBuffer.append(Long.toString(j));
            return;
        }
        if (i2 < 0) {
            stringBuffer.append('-');
            if (i2 == Integer.MIN_VALUE) {
                stringBuffer.append("2147483648");
                return;
            }
            i2 = -i2;
        }
        if (i2 < 10) {
            stringBuffer.append((char) (i2 + 48));
        } else {
            if (i2 >= 100) {
                stringBuffer.append(Integer.toString(i2));
                return;
            }
            int i3 = ((i2 + 1) * 13421772) >> 27;
            stringBuffer.append((char) (i3 + 48));
            stringBuffer.append((char) (((i2 - (i3 << 3)) - (i3 + i3)) + 48));
        }
    }
}

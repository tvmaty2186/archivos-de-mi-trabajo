package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzagb {
    /* JADX WARN: Code duplicated, block: B:19:0x0023 A[RETURN] */
    public static boolean zza(Object[] objArr, Object obj) {
        if (objArr != null) {
            int iMax = Math.max(0, 0);
            if (obj == null) {
                while (iMax < objArr.length) {
                    if (objArr[iMax] != null) {
                        iMax++;
                    } else if (iMax != -1) {
                        return true;
                    }
                }
            } else {
                while (iMax < objArr.length) {
                    if (!obj.equals(objArr[iMax])) {
                        iMax++;
                    } else if (iMax != -1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

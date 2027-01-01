package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzrk {
    public static Object[] zza(Object[] objArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            zzb(objArr[i3], i3);
        }
        return objArr;
    }

    public static Object zzb(Object obj, int i2) {
        if (obj != null) {
            return obj;
        }
        j2b.o(jl5.j(new StringBuilder(String.valueOf(i2).length() + 9), "at index ", i2));
        return null;
    }
}

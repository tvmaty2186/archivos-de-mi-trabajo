package com.google.android.gms.internal.common;

import defpackage.j2b;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zzai {
    public static Object[] zza(Object[] objArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                j2b.o(jl5.j(new StringBuilder(String.valueOf(i3).length() + 9), "at index ", i3));
                return null;
            }
        }
        return objArr;
    }
}

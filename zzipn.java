package com.google.android.gms.internal.ads;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzipn {
    public static Object zza(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        j2b.o(str);
        return null;
    }

    public static Object zzb(Object obj) {
        if (obj != null) {
            return obj;
        }
        j2b.o("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public static void zzc(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        j2b.h(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }
}

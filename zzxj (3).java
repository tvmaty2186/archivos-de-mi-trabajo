package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzxj {
    static final zzxj zzb;

    static {
        zzxj zzxhVar = null;
        if (zzwu.zza()) {
            try {
                zzxhVar = new zzxh(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
            }
        }
        if (zzxhVar == null) {
            zzxhVar = new zzxi();
        }
        zzb = zzxhVar;
    }

    public /* synthetic */ zzxj(byte[] bArr) {
    }

    public abstract boolean zza(AccessibleObject accessibleObject, Object obj);
}

package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjy extends zzkj {
    public zzjy(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3) {
        super(zzivVar, "ExKA4wjDRRYdztAsabUEoV5NOADo4vSkAwQNa4IGw0yLC0NQlDOhDdBTfDT5YHOb", "1Gz3ZRhjJNvXJ0g284S9b/dpVAajMMfg8CE3pBcFNFA=", zzadVar, i2, 73);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        try {
            boolean zBooleanValue = ((Boolean) this.zze.invoke(null, this.zza.zzb())).booleanValue();
            zzad zzadVar = this.zzd;
            int i2 = 1;
            if (true == zBooleanValue) {
                i2 = 2;
            }
            zzadVar.zzac(i2);
        } catch (InvocationTargetException unused) {
            this.zzd.zzac(3);
        }
    }
}

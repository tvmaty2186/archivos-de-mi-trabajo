package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdc extends zzbee {
    public zzbdc(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3) {
        super(zzbcrVar, "3AhSPry/E1fYNbnF2O83WMVkZBW0B8/z3oPj99Oii/90cvunh/rZO+lax0shEYak", "OKFACVZrXxQ1sI0SAr7pfIH1wzltllJwYiKIbizZ+ng=", zzayjVar, i2, 89);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        String str = (String) this.zze.invoke(null, null);
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            zzayjVar.zzaf(str);
        }
    }
}

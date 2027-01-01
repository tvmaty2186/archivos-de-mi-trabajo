package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdl extends zzbee {
    private final zzbcs zzh;

    public zzbdl(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3, zzbcs zzbcsVar) {
        super(zzbcrVar, "E/sg0vUYFi5Bw2LDcnUx8YELJ5gJbWpKSsyXBS4wtTA0vM6aRXc8TfjEIpMXOBOU", "C6Zx/ReDfes3xuOLYM/P73Od5EVB6nq/3rtPt/P4yDY=", zzayjVar, i2, 85);
        this.zzh = zzbcsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        Method method = this.zze;
        zzbcs zzbcsVar = this.zzh;
        long[] jArr = (long[]) method.invoke(null, Long.valueOf(zzbcsVar.zzf()), Long.valueOf(zzbcsVar.zzg()), Long.valueOf(zzbcsVar.zzi()), Long.valueOf(zzbcsVar.zzh()));
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            zzayjVar.zzad(jArr[0]);
            zzayjVar.zzae(jArr[1]);
        }
    }
}

package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdi extends zzbee {
    private final long zzh;

    public zzbdi(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, long j, int i2, int i3) {
        super(zzbcrVar, "GN3pwajeSKC9vStuq8/7toSg5Hl8NuHCGYd/lap9KB2W9wK7JFaYvfpiW9ms3dza", "qP7oA5YZCnlM0GasGhjRykxMC65mV5SDJ64BQ3cUrQM=", zzayjVar, i2, 25);
        this.zzh = j;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.zze.invoke(null, null)).longValue();
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            try {
                zzayjVar.zzaj(jLongValue);
                long j = this.zzh;
                if (j != 0) {
                    zzayjVar.zzk(jLongValue - j);
                    zzayjVar.zzn(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

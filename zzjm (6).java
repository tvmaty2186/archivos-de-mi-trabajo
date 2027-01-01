package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjm extends zzkj {
    private final long zzh;

    public zzjm(zziv zzivVar, String str, String str2, zzad zzadVar, long j, int i2, int i3) {
        super(zzivVar, "6Tbgi6IQESKZikJOpZcClcVJxza1rhAf3nfasZu/vDcTd3loITpTNbH23xjyLA5L", "g107GCb4k6+PXON8scRHoxvRnyAK9ZOpFHjKTWKkbXc=", zzadVar, i2, 25);
        this.zzh = j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.zze.invoke(null, null)).longValue();
        zzad zzadVar = this.zzd;
        synchronized (zzadVar) {
            try {
                zzadVar.zzY(jLongValue);
                long j = this.zzh;
                if (j != 0) {
                    zzadVar.zzk(jLongValue - j);
                    zzadVar.zzn(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

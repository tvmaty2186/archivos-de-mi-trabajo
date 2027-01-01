package com.google.android.gms.internal.pal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzez extends zzfg {
    public zzez(zzdu zzduVar, String str, String str2, zzr zzrVar, int i2, int i3) {
        super(zzduVar, "sdX902x/AS9226TxUXaqji9wP1uHqRQA8nkg2YMN1TcruTTaw008l9z5V3jZGjLO", "z3i9M2k4RJ/f7GArNBcGbUcpUFpuRmLev6S20UO7Vqs=", zzrVar, i2, 51);
    }

    @Override // com.google.android.gms.internal.pal.zzfg
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.zze) {
            zzdp zzdpVar = new zzdp((String) this.zzf.invoke(null, null));
            this.zze.zzp(zzdpVar.zza.longValue());
            this.zze.zzq(zzdpVar.zzb.longValue());
        }
    }
}

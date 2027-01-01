package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzju extends zzkj {
    private final zzhy zzh;
    private final long zzi;
    private final long zzj;

    public zzju(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3, zzhy zzhyVar, long j, long j2) {
        super(zzivVar, "1MiCMWad12oLn5alnMxHwTvbBZm7RpaUcGFZ/LjrpVbPksWcBk53Qc+euKdOo/dG", "/cnUVQvNHFqi3ggOmiA4o/IdQSFHoegJ/H9a2xERT14=", zzadVar, i2, 11);
        this.zzh = zzhyVar;
        this.zzi = j;
        this.zzj = j2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzhy zzhyVar = this.zzh;
        if (zzhyVar != null) {
            zzhw zzhwVar = new zzhw((String) this.zze.invoke(null, zzhyVar.zzb(), Long.valueOf(this.zzi), Long.valueOf(this.zzj)));
            zzad zzadVar = this.zzd;
            synchronized (zzadVar) {
                try {
                    zzadVar.zzf(zzhwVar.zza.longValue());
                    if (zzhwVar.zzb.longValue() >= 0) {
                        zzadVar.zzT(zzhwVar.zzb.longValue());
                    }
                    if (zzhwVar.zzc.longValue() >= 0) {
                        zzadVar.zzU(zzhwVar.zzc.longValue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}

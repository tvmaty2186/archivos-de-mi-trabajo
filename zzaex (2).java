package com.google.ads.interactivemedia.v3.internal;

import defpackage.x7c;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzaex {
    private static volatile int zza = 100;

    public abstract void zza(Object obj, int i2, long j);

    public abstract void zzb(Object obj, int i2, int i3);

    public abstract void zzc(Object obj, int i2, long j);

    public abstract void zzd(Object obj, int i2, zzabt zzabtVar);

    public abstract void zze(Object obj, int i2, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract Object zzh(Object obj);

    public abstract void zzi(Object obj, Object obj2);

    public abstract void zzj(Object obj);

    public final boolean zzk(Object obj, zzaeh zzaehVar, int i2) throws IOException {
        int iZzc = zzaehVar.zzc();
        int i3 = iZzc >>> 3;
        int i4 = iZzc & 7;
        if (i4 == 0) {
            zza(obj, i3, zzaehVar.zzg());
            return true;
        }
        if (i4 == 1) {
            zzc(obj, i3, zzaehVar.zzi());
            return true;
        }
        if (i4 == 2) {
            zzd(obj, i3, zzaehVar.zzp());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i2 != 0) {
                    return false;
                }
                x7c.k("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 == 5) {
                zzb(obj, i3, zzaehVar.zzj());
                return true;
            }
            x7c.e();
            return false;
        }
        Object objZzf = zzf();
        int i5 = i3 << 3;
        int i6 = i2 + 1;
        if (i6 >= zza) {
            x7c.k("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (zzaehVar.zzb() != Integer.MAX_VALUE && zzk(objZzf, zzaehVar, i6)) {
        }
        if ((i5 | 4) == zzaehVar.zzc()) {
            zze(obj, i3, zzg(objZzf));
            return true;
        }
        x7c.k("Protocol message end-group tag did not match expected tag.");
        return false;
    }
}

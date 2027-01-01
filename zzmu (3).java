package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzmu<T, B> {
    private static volatile int zza = 100;

    public abstract int zza(T t);

    public abstract B zza();

    public abstract T zza(T t, T t2);

    public abstract void zza(B b, int i2, int i3);

    public abstract void zza(B b, int i2, long j);

    public abstract void zza(B b, int i2, zziy zziyVar);

    public abstract void zza(B b, int i2, T t);

    public abstract void zza(T t, zznl zznlVar) throws IOException;

    public abstract boolean zza(zzmf zzmfVar);

    public final boolean zza(B b, zzmf zzmfVar, int i2) throws IOException {
        int iZzd = zzmfVar.zzd();
        int i3 = iZzd >>> 3;
        int i4 = iZzd & 7;
        if (i4 == 0) {
            zzb(b, i3, zzmfVar.zzl());
            return true;
        }
        if (i4 == 1) {
            zza(b, i3, zzmfVar.zzk());
            return true;
        }
        if (i4 == 2) {
            zza((Object) b, i3, zzmfVar.zzp());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i2 != 0) {
                    return false;
                }
                throw zzkp.zzb();
            }
            if (i4 != 5) {
                throw zzkp.zza();
            }
            zza((Object) b, i3, zzmfVar.zzf());
            return true;
        }
        B bZza = zza();
        int i5 = 4 | (i3 << 3);
        int i6 = i2 + 1;
        if (i6 >= zza) {
            throw zzkp.zzh();
        }
        while (zzmfVar.zzc() != Integer.MAX_VALUE && zza(bZza, zzmfVar, i6)) {
        }
        if (i5 != zzmfVar.zzd()) {
            throw zzkp.zzb();
        }
        zza(b, i3, zze(bZza));
        return true;
    }

    public abstract int zzb(T t);

    public abstract void zzb(B b, int i2, long j);

    public abstract void zzb(T t, zznl zznlVar) throws IOException;

    public abstract void zzb(Object obj, B b);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t);

    public abstract T zzd(Object obj);

    public abstract T zze(B b);

    public abstract void zzf(Object obj);
}

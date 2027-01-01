package com.google.android.gms.internal.pal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzafi {
    public abstract int zza(Object obj);

    public abstract int zzb(Object obj);

    public abstract Object zzc(Object obj);

    public abstract Object zzd(Object obj);

    public abstract Object zze(Object obj, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract void zzh(Object obj, int i2, int i3);

    public abstract void zzi(Object obj, int i2, long j);

    public abstract void zzj(Object obj, int i2, Object obj2);

    public abstract void zzk(Object obj, int i2, zzaby zzabyVar);

    public abstract void zzl(Object obj, int i2, long j);

    public abstract void zzm(Object obj);

    public abstract void zzn(Object obj, Object obj2);

    public abstract void zzo(Object obj, Object obj2);

    public abstract void zzp(Object obj, zzaga zzagaVar) throws IOException;

    public final boolean zzq(Object obj, zzaeq zzaeqVar) throws IOException {
        int iZzd = zzaeqVar.zzd();
        int i2 = iZzd >>> 3;
        int i3 = iZzd & 7;
        if (i3 == 0) {
            zzl(obj, i2, zzaeqVar.zzl());
            return true;
        }
        if (i3 == 1) {
            zzi(obj, i2, zzaeqVar.zzk());
            return true;
        }
        if (i3 == 2) {
            zzk(obj, i2, zzaeqVar.zzp());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw zzadi.zza();
            }
            zzh(obj, i2, zzaeqVar.zzf());
            return true;
        }
        Object objZzf = zzf();
        int i4 = 4 | (i2 << 3);
        while (zzaeqVar.zzc() != Integer.MAX_VALUE && zzq(objZzf, zzaeqVar)) {
        }
        if (i4 != zzaeqVar.zzd()) {
            throw zzadi.zzb();
        }
        zzg(objZzf);
        zzj(obj, i2, objZzf);
        return true;
    }

    public abstract boolean zzr(zzaeq zzaeqVar);
}

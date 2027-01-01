package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzjd extends zzbf {
    private final int zzb;
    private final zzzp zzc;

    public zzjd(boolean z, zzzp zzzpVar) {
        this.zzc = zzzpVar;
        this.zzb = zzzpVar.zza();
    }

    private final int zzw(int i2, boolean z) {
        if (z) {
            return this.zzc.zzb(i2);
        }
        if (i2 >= this.zzb - 1) {
            return -1;
        }
        return i2 + 1;
    }

    private final int zzx(int i2, boolean z) {
        if (z) {
            return this.zzc.zzc(i2);
        }
        if (i2 <= 0) {
            return -1;
        }
        return i2 - 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final zzbe zzb(int i2, zzbe zzbeVar, long j) {
        int iZzq = zzq(i2);
        int iZzu = zzu(iZzq);
        int iZzt = zzt(iZzq);
        zzs(iZzq).zzb(i2 - iZzu, zzbeVar, j);
        Object objZzv = zzv(iZzq);
        if (!zzbe.zza.equals(zzbeVar.zzb)) {
            objZzv = Pair.create(objZzv, zzbeVar.zzb);
        }
        zzbeVar.zzb = objZzv;
        zzbeVar.zzn += iZzt;
        zzbeVar.zzo += iZzt;
        return zzbeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final zzbd zzd(int i2, zzbd zzbdVar, boolean z) {
        int iZzp = zzp(i2);
        int iZzu = zzu(iZzp);
        zzs(iZzp).zzd(i2 - zzt(iZzp), zzbdVar, z);
        zzbdVar.zzc += iZzu;
        if (z) {
            Object objZzv = zzv(iZzp);
            Object obj = zzbdVar.zzb;
            obj.getClass();
            zzbdVar.zzb = Pair.create(objZzv, obj);
        }
        return zzbdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final int zze(Object obj) {
        int iZze;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            int iZzr = zzr(obj2);
            if (iZzr != -1 && (iZze = zzs(iZzr).zze(obj3)) != -1) {
                return zzt(iZzr) + iZze;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final Object zzf(int i2) {
        int iZzp = zzp(i2);
        return Pair.create(zzv(iZzp), zzs(iZzp).zzf(i2 - zzt(iZzp)));
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final int zzh(int i2, int i3, boolean z) {
        int iZzq = zzq(i2);
        int iZzu = zzu(iZzq);
        int iZzh = zzs(iZzq).zzh(i2 - iZzu, i3 == 2 ? 0 : i3, z);
        if (iZzh != -1) {
            return iZzu + iZzh;
        }
        int iZzw = zzw(iZzq, z);
        while (iZzw != -1 && zzs(iZzw).zzg()) {
            iZzw = zzw(iZzw, z);
        }
        if (iZzw != -1) {
            return zzs(iZzw).zzk(z) + zzu(iZzw);
        }
        if (i3 == 2) {
            return zzk(z);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final int zzi(int i2, int i3, boolean z) {
        int iZzq = zzq(i2);
        int iZzu = zzu(iZzq);
        int iZzi = zzs(iZzq).zzi(i2 - iZzu, 0, false);
        if (iZzi != -1) {
            return iZzu + iZzi;
        }
        int iZzx = zzx(iZzq, false);
        while (iZzx != -1 && zzs(iZzx).zzg()) {
            iZzx = zzx(iZzx, false);
        }
        if (iZzx == -1) {
            return -1;
        }
        return zzs(iZzx).zzj(false) + zzu(iZzx);
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final int zzj(boolean z) {
        int i2 = this.zzb;
        if (i2 != 0) {
            int iZzd = z ? this.zzc.zzd() : i2 - 1;
            while (zzs(iZzd).zzg()) {
                iZzd = zzx(iZzd, z);
                if (iZzd == -1) {
                }
            }
            return zzs(iZzd).zzj(z) + zzu(iZzd);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final int zzk(boolean z) {
        if (this.zzb != 0) {
            int iZze = z ? this.zzc.zze() : 0;
            while (zzs(iZze).zzg()) {
                iZze = zzw(iZze, z);
                if (iZze == -1) {
                }
            }
            return zzs(iZze).zzk(z) + zzu(iZze);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    public final zzbd zzo(Object obj, zzbd zzbdVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iZzr = zzr(obj2);
        int iZzu = zzu(iZzr);
        zzs(iZzr).zzo(obj3, zzbdVar);
        zzbdVar.zzc += iZzu;
        zzbdVar.zzb = obj;
        return zzbdVar;
    }

    public abstract int zzp(int i2);

    public abstract int zzq(int i2);

    public abstract int zzr(Object obj);

    public abstract zzbf zzs(int i2);

    public abstract int zzt(int i2);

    public abstract int zzu(int i2);

    public abstract Object zzv(int i2);
}

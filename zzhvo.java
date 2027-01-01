package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhvo extends zzihc implements zziij {
    private static final zzhvo zzf;
    private int zza;
    private zzhvg zzb;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        zzhvo zzhvoVar = new zzhvo();
        zzf = zzhvoVar;
        zzihc.zzbv(zzhvo.class, zzhvoVar);
    }

    private zzhvo() {
    }

    public static zzhvn zzc() {
        return (zzhvn) zzf.zzbn();
    }

    public final zzhvg zza() {
        zzhvg zzhvgVar = this.zzb;
        return zzhvgVar == null ? zzhvg.zzd() : zzhvgVar;
    }

    public final int zzb() {
        return this.zzd;
    }

    public final /* synthetic */ void zzd(zzhvg zzhvgVar) {
        Objects.requireNonNull(zzhvgVar);
        this.zzb = zzhvgVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzhvo();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhvn(bArr);
    }

    public final /* synthetic */ void zze(int i2) {
        this.zzd = i2;
    }

    public final int zzh() {
        int i2 = this.zzc;
        int i3 = 2;
        if (i2 != 0) {
            if (i2 == 1) {
                i3 = 3;
            } else if (i2 != 2) {
                i3 = i2 != 3 ? 0 : 5;
            } else {
                i3 = 4;
            }
        }
        if (i3 == 0) {
            return 1;
        }
        return i3;
    }

    public final int zzi() {
        int iZza = zzhwc.zza(this.zze);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    public final /* synthetic */ void zzj(int i2) {
        this.zzc = zzhvh.zza(i2);
    }

    public final /* synthetic */ void zzk(int i2) {
        this.zze = i2 - 2;
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhvc extends zzihc implements zziij {
    private static final zzhvc zze;
    private int zza;
    private zzhve zzb;
    private int zzc;
    private int zzd;

    static {
        zzhvc zzhvcVar = new zzhvc();
        zze = zzhvcVar;
        zzihc.zzbv(zzhvc.class, zzhvcVar);
    }

    private zzhvc() {
    }

    public static zzhvc zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhvc) zzihc.zzbU(zze, zzifxVar, zzigmVar);
    }

    public static zzhvb zze() {
        return (zzhvb) zze.zzbn();
    }

    public static zzhvc zzg() {
        return zze;
    }

    public final zzhve zza() {
        zzhve zzhveVar = this.zzb;
        return zzhveVar == null ? zzhve.zzd() : zzhveVar;
    }

    public final int zzb() {
        return this.zzc;
    }

    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzhvc();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhvb(bArr);
    }

    public final /* synthetic */ void zzh(zzhve zzhveVar) {
        Objects.requireNonNull(zzhveVar);
        this.zzb = zzhveVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzi(int i2) {
        this.zzc = i2;
    }
}

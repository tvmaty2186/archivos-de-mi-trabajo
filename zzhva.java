package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhva extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhva zzf;
    private int zzb;
    private int zzc;
    private zzhve zzd;
    private zzifx zze = zzifx.zza;

    static {
        zzhva zzhvaVar = new zzhva();
        zzf = zzhvaVar;
        zzihc.zzbv(zzhva.class, zzhvaVar);
    }

    private zzhva() {
    }

    public static zzhva zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhva) zzihc.zzbU(zzf, zzifxVar, zzigmVar);
    }

    public static zzhuz zze() {
        return (zzhuz) zzf.zzbn();
    }

    public static zzhva zzg() {
        return zzf;
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhve zzb() {
        zzhve zzhveVar = this.zzd;
        return zzhveVar == null ? zzhve.zzd() : zzhveVar;
    }

    public final zzifx zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzhva();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhuz(bArr);
    }

    public final /* synthetic */ void zzh(zzhve zzhveVar) {
        Objects.requireNonNull(zzhveVar);
        this.zzd = zzhveVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzi(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zze = zzifxVar;
    }
}

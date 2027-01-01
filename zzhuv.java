package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhuv extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhuv zzf;
    private int zzb;
    private int zzc;
    private zzifx zzd = zzifx.zza;
    private zzhux zze;

    static {
        zzhuv zzhuvVar = new zzhuv();
        zzf = zzhuvVar;
        zzihc.zzbv(zzhuv.class, zzhuvVar);
    }

    private zzhuv() {
    }

    public static zzhuv zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhuv) zzihc.zzbU(zzf, zzifxVar, zzigmVar);
    }

    public static zzhuu zze() {
        return (zzhuu) zzf.zzbn();
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzifx zzb() {
        return this.zzd;
    }

    public final zzhux zzc() {
        zzhux zzhuxVar = this.zze;
        return zzhuxVar == null ? zzhux.zze() : zzhuxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzhuv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhuu(bArr);
    }

    public final /* synthetic */ void zzg(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzd = zzifxVar;
    }

    public final /* synthetic */ void zzh(zzhux zzhuxVar) {
        Objects.requireNonNull(zzhuxVar);
        this.zze = zzhuxVar;
        this.zzb |= 1;
    }
}

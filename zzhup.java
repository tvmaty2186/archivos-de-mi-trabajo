package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhup extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhup zzf;
    private int zzb;
    private int zzc;
    private zzhur zzd;
    private zzifx zze = zzifx.zza;

    static {
        zzhup zzhupVar = new zzhup();
        zzf = zzhupVar;
        zzihc.zzbv(zzhup.class, zzhupVar);
    }

    private zzhup() {
    }

    public static zzhup zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhup) zzihc.zzbU(zzf, zzifxVar, zzigmVar);
    }

    public static zzhuo zze() {
        return (zzhuo) zzf.zzbn();
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhur zzb() {
        zzhur zzhurVar = this.zzd;
        return zzhurVar == null ? zzhur.zzh() : zzhurVar;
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
            return new zzhup();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhuo(bArr);
    }

    public final /* synthetic */ void zzg(zzhur zzhurVar) {
        Objects.requireNonNull(zzhurVar);
        this.zzd = zzhurVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzh(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zze = zzifxVar;
    }
}

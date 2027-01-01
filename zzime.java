package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzime extends zzihc implements zziij {
    private static final zzime zzf;
    private int zza;
    private int zzb;
    private String zzc = "";
    private zzifx zzd;
    private zzifx zze;

    static {
        zzime zzimeVar = new zzime();
        zzf = zzimeVar;
        zzihc.zzbv(zzime.class, zzimeVar);
    }

    private zzime() {
        zzifx zzifxVar = zzifx.zza;
        this.zzd = zzifxVar;
        this.zze = zzifxVar;
    }

    public static zzimc zzc() {
        return (zzimc) zzf.zzbn();
    }

    public final /* synthetic */ void zzd(String str) {
        this.zza |= 2;
        this.zzc = "image/png";
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zza", "zzb", zzimd.zza, "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzime();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzimc(bArr);
    }

    public final /* synthetic */ void zze(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 4;
        this.zzd = zzifxVar;
    }

    public final /* synthetic */ void zzh(int i2) {
        this.zzb = 1;
        this.zza = 1 | this.zza;
    }
}

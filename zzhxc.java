package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhxc extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhxc zzd;
    private int zzb;
    private zzifx zzc = zzifx.zza;

    static {
        zzhxc zzhxcVar = new zzhxc();
        zzd = zzhxcVar;
        zzihc.zzbv(zzhxc.class, zzhxcVar);
    }

    private zzhxc() {
    }

    public static zzhxc zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhxc) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhxb zzd() {
        return (zzhxb) zzd.zzbn();
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzifx zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhxc();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhxb(bArr);
    }

    public final /* synthetic */ void zze(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzc = zzifxVar;
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhuh extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhuh zzd;
    private int zzb;
    private zzifx zzc = zzifx.zza;

    static {
        zzhuh zzhuhVar = new zzhuh();
        zzd = zzhuhVar;
        zzihc.zzbv(zzhuh.class, zzhuhVar);
    }

    private zzhuh() {
    }

    public static zzhuh zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhuh) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhug zzd() {
        return (zzhug) zzd.zzbn();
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
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhuh();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhug(bArr);
    }

    public final /* synthetic */ void zze(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzc = zzifxVar;
    }
}

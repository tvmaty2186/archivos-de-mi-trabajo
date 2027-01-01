package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhvv extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhvv zze;
    private int zzb;
    private int zzc;
    private zzhvx zzd;

    static {
        zzhvv zzhvvVar = new zzhvv();
        zze = zzhvvVar;
        zzihc.zzbv(zzhvv.class, zzhvvVar);
    }

    private zzhvv() {
    }

    public static zzhvv zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhvv) zzihc.zzbU(zze, zzifxVar, zzigmVar);
    }

    public static zzhvu zzd() {
        return (zzhvu) zze.zzbn();
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhvx zzb() {
        zzhvx zzhvxVar = this.zzd;
        return zzhvxVar == null ? zzhvx.zzd() : zzhvxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzhvv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhvu(bArr);
    }

    public final /* synthetic */ void zze(zzhvx zzhvxVar) {
        Objects.requireNonNull(zzhvxVar);
        this.zzd = zzhvxVar;
        this.zzb |= 1;
    }
}

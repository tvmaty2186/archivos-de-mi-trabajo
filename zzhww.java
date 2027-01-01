package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhww extends zzihc implements zziij {
    private static final zzhww zze;
    private int zza;
    private int zzb;
    private zzhxa zzc;
    private zzifx zzd = zzifx.zza;

    static {
        zzhww zzhwwVar = new zzhww();
        zze = zzhwwVar;
        zzihc.zzbv(zzhww.class, zzhwwVar);
    }

    private zzhww() {
    }

    public static zzhww zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhww) zzihc.zzbU(zze, zzifxVar, zzigmVar);
    }

    public static zzhwv zze() {
        return (zzhwv) zze.zzbn();
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzhxa zzb() {
        zzhxa zzhxaVar = this.zzc;
        return zzhxaVar == null ? zzhxa.zzc() : zzhxaVar;
    }

    public final zzifx zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzhww();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhwv(bArr);
    }

    public final /* synthetic */ void zzg(zzhxa zzhxaVar) {
        Objects.requireNonNull(zzhxaVar);
        this.zzc = zzhxaVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzh(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzd = zzifxVar;
    }
}

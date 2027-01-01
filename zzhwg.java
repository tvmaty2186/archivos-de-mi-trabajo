package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhwg extends zzihc implements zziij {
    private static final zzhwg zze;
    private int zza;
    private zzhwi zzb;
    private int zzc;
    private zzifx zzd = zzifx.zza;

    static {
        zzhwg zzhwgVar = new zzhwg();
        zze = zzhwgVar;
        zzihc.zzbv(zzhwg.class, zzhwgVar);
    }

    private zzhwg() {
    }

    public static zzhwg zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhwg) zzihc.zzbU(zze, zzifxVar, zzigmVar);
    }

    public static zzhwf zze() {
        return (zzhwf) zze.zzbn();
    }

    public final zzhwi zza() {
        zzhwi zzhwiVar = this.zzb;
        return zzhwiVar == null ? zzhwi.zzc() : zzhwiVar;
    }

    public final int zzb() {
        return this.zzc;
    }

    public final zzifx zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzhwg();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhwf(bArr);
    }

    public final /* synthetic */ void zzg(zzhwi zzhwiVar) {
        Objects.requireNonNull(zzhwiVar);
        this.zzb = zzhwiVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzh(int i2) {
        this.zzc = i2;
    }

    public final /* synthetic */ void zzi(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzd = zzifxVar;
    }
}

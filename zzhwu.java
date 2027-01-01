package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhwu extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhwu zzg;
    private int zzb;
    private int zzc;
    private zzhwq zzd;
    private zzifx zze;
    private zzifx zzf;

    static {
        zzhwu zzhwuVar = new zzhwu();
        zzg = zzhwuVar;
        zzihc.zzbv(zzhwu.class, zzhwuVar);
    }

    private zzhwu() {
        zzifx zzifxVar = zzifx.zza;
        this.zze = zzifxVar;
        this.zzf = zzifxVar;
    }

    public static zzhwu zze(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhwu) zzihc.zzbU(zzg, zzifxVar, zzigmVar);
    }

    public static zzhwt zzg() {
        return (zzhwt) zzg.zzbn();
    }

    public static zzhwu zzh() {
        return zzg;
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhwq zzb() {
        zzhwq zzhwqVar = this.zzd;
        return zzhwqVar == null ? zzhwq.zze() : zzhwqVar;
    }

    public final zzifx zzc() {
        return this.zze;
    }

    public final zzifx zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzg, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new zzhwu();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhwt(bArr);
    }

    public final /* synthetic */ void zzi(int i2) {
        this.zzc = 0;
    }

    public final /* synthetic */ void zzj(zzhwq zzhwqVar) {
        Objects.requireNonNull(zzhwqVar);
        this.zzd = zzhwqVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzk(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zze = zzifxVar;
    }

    public final /* synthetic */ void zzl(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzf = zzifxVar;
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhws extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhws zzk;
    private int zzb;
    private int zzc;
    private zzhwu zzd;
    private zzifx zze;
    private zzifx zzf;
    private zzifx zzg;
    private zzifx zzh;
    private zzifx zzi;
    private zzifx zzj;

    static {
        zzhws zzhwsVar = new zzhws();
        zzk = zzhwsVar;
        zzihc.zzbv(zzhws.class, zzhwsVar);
    }

    private zzhws() {
        zzifx zzifxVar = zzifx.zza;
        this.zze = zzifxVar;
        this.zzf = zzifxVar;
        this.zzg = zzifxVar;
        this.zzh = zzifxVar;
        this.zzi = zzifxVar;
        this.zzj = zzifxVar;
    }

    public static zzhws zzj(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhws) zzihc.zzbU(zzk, zzifxVar, zzigmVar);
    }

    public static zzhwr zzk() {
        return (zzhwr) zzk.zzbn();
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhwu zzb() {
        zzhwu zzhwuVar = this.zzd;
        return zzhwuVar == null ? zzhwu.zzh() : zzhwuVar;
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
            return zzihc.zzbx(zzk, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (iOrdinal == 3) {
            return new zzhws();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhwr(bArr);
    }

    public final zzifx zze() {
        return this.zzg;
    }

    public final zzifx zzg() {
        return this.zzh;
    }

    public final zzifx zzh() {
        return this.zzi;
    }

    public final zzifx zzi() {
        return this.zzj;
    }

    public final /* synthetic */ void zzl(int i2) {
        this.zzc = 0;
    }

    public final /* synthetic */ void zzm(zzhwu zzhwuVar) {
        Objects.requireNonNull(zzhwuVar);
        this.zzd = zzhwuVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzn(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zze = zzifxVar;
    }

    public final /* synthetic */ void zzo(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzf = zzifxVar;
    }

    public final /* synthetic */ void zzp(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzg = zzifxVar;
    }

    public final /* synthetic */ void zzq(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzh = zzifxVar;
    }

    public final /* synthetic */ void zzr(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzi = zzifxVar;
    }

    public final /* synthetic */ void zzs(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzj = zzifxVar;
    }
}

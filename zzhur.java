package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhur extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhur zzg;
    private int zzb;
    private int zzc;
    private zzhun zzd;
    private zzifx zze;
    private zzifx zzf;

    static {
        zzhur zzhurVar = new zzhur();
        zzg = zzhurVar;
        zzihc.zzbv(zzhur.class, zzhurVar);
    }

    private zzhur() {
        zzifx zzifxVar = zzifx.zza;
        this.zze = zzifxVar;
        this.zzf = zzifxVar;
    }

    public static zzhur zze(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhur) zzihc.zzbU(zzg, zzifxVar, zzigmVar);
    }

    public static zzhuq zzg() {
        return (zzhuq) zzg.zzbn();
    }

    public static zzhur zzh() {
        return zzg;
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhun zzb() {
        zzhun zzhunVar = this.zzd;
        return zzhunVar == null ? zzhun.zzc() : zzhunVar;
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
            return new zzhur();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhuq(bArr);
    }

    public final /* synthetic */ void zzi(zzhun zzhunVar) {
        Objects.requireNonNull(zzhunVar);
        this.zzd = zzhunVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzj(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zze = zzifxVar;
    }

    public final /* synthetic */ void zzk(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzf = zzifxVar;
    }
}

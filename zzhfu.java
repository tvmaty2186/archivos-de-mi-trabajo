package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhfu extends zzihc implements zziij {
    private static final zzhfu zzf;
    private int zza;
    private zzhfr zzb;
    private zziji zzc;
    private zziho zzd = zzihc.zzbN();
    private zzihn zze = zzihc.zzbF();

    static {
        zzhfu zzhfuVar = new zzhfu();
        zzf = zzhfuVar;
        zzihc.zzbv(zzhfu.class, zzhfuVar);
    }

    private zzhfu() {
    }

    public static zzhft zza() {
        return (zzhft) zzf.zzbn();
    }

    public final /* synthetic */ void zzb(zzhfr zzhfrVar) {
        Objects.requireNonNull(zzhfrVar);
        this.zzb = zzhfrVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzc(Iterable iterable) {
        zzihn zzihnVar = this.zze;
        if (!zzihnVar.zza()) {
            this.zze = zzihc.zzbG(zzihnVar);
        }
        zzifg.zzaW(iterable, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004%", new Object[]{"zza", "zzb", "zzc", "zzd", zziji.class, "zze"});
        }
        if (iOrdinal == 3) {
            return new zzhfu();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhft(bArr);
    }
}

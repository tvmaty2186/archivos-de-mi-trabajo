package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhvs extends zzihc implements zziij {
    private static final zzhvs zze;
    private String zza = "";
    private int zzb;
    private int zzc;
    private int zzd;

    static {
        zzhvs zzhvsVar = new zzhvs();
        zze = zzhvsVar;
        zzihc.zzbv(zzhvs.class, zzhvsVar);
    }

    private zzhvs() {
    }

    public static zzhvr zza() {
        return (zzhvr) zze.zzbn();
    }

    public final /* synthetic */ void zzb(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void zzc(int i2) {
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzhvs();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhvr(bArr);
    }

    public final /* synthetic */ void zze(int i2) {
        this.zzb = zzhvh.zza(i2);
    }

    public final /* synthetic */ void zzg(int i2) {
        this.zzd = i2 == 1 ? zzihp.zza() : i2 - 2;
    }
}

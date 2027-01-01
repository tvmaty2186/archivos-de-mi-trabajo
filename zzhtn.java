package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhtn extends zzihc implements zziij {
    private static final zzhtn zze;
    private int zza;
    private int zzb;
    private zzhtr zzc;
    private zzifx zzd = zzifx.zza;

    static {
        zzhtn zzhtnVar = new zzhtn();
        zze = zzhtnVar;
        zzihc.zzbv(zzhtn.class, zzhtnVar);
    }

    private zzhtn() {
    }

    public static zzhtm zzd() {
        return (zzhtm) zze.zzbn();
    }

    public static zzhtn zze() {
        return zze;
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzhtr zzb() {
        zzhtr zzhtrVar = this.zzc;
        return zzhtrVar == null ? zzhtr.zzc() : zzhtrVar;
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
            return new zzhtn();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhtm(bArr);
    }

    public final /* synthetic */ void zzg(zzhtr zzhtrVar) {
        Objects.requireNonNull(zzhtrVar);
        this.zzc = zzhtrVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzh(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzd = zzifxVar;
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhtp extends zzihc implements zziij {
    private static final zzhtp zzd;
    private int zza;
    private zzhtr zzb;
    private int zzc;

    static {
        zzhtp zzhtpVar = new zzhtp();
        zzd = zzhtpVar;
        zzihc.zzbv(zzhtp.class, zzhtpVar);
    }

    private zzhtp() {
    }

    public static zzhto zzc() {
        return (zzhto) zzd.zzbn();
    }

    public static zzhtp zzd() {
        return zzd;
    }

    public final zzhtr zza() {
        zzhtr zzhtrVar = this.zzb;
        return zzhtrVar == null ? zzhtr.zzc() : zzhtrVar;
    }

    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhtp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhto(bArr);
    }

    public final /* synthetic */ void zze(zzhtr zzhtrVar) {
        Objects.requireNonNull(zzhtrVar);
        this.zzb = zzhtrVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzg(int i2) {
        this.zzc = i2;
    }
}

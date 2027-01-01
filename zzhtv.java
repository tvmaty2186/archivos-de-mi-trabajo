package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhtv extends zzihc implements zziij {
    private static final zzhtv zzd;
    private int zza;
    private zzhtx zzb;
    private int zzc;

    static {
        zzhtv zzhtvVar = new zzhtv();
        zzd = zzhtvVar;
        zzihc.zzbv(zzhtv.class, zzhtvVar);
    }

    private zzhtv() {
    }

    public static zzhtv zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhtv) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhtu zzd() {
        return (zzhtu) zzd.zzbn();
    }

    public final zzhtx zza() {
        zzhtx zzhtxVar = this.zzb;
        return zzhtxVar == null ? zzhtx.zzc() : zzhtxVar;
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
            return new zzhtv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhtu(bArr);
    }

    public final /* synthetic */ void zze(zzhtx zzhtxVar) {
        Objects.requireNonNull(zzhtxVar);
        this.zzb = zzhtxVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzg(int i2) {
        this.zzc = i2;
    }
}

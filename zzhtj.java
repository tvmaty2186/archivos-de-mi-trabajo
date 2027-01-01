package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhtj extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhtj zzf;
    private int zzb;
    private int zzc;
    private zzhtn zzd;
    private zzhva zze;

    static {
        zzhtj zzhtjVar = new zzhtj();
        zzf = zzhtjVar;
        zzihc.zzbv(zzhtj.class, zzhtjVar);
    }

    private zzhtj() {
    }

    public static zzhtj zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhtj) zzihc.zzbU(zzf, zzifxVar, zzigmVar);
    }

    public static zzhti zze() {
        return (zzhti) zzf.zzbn();
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhtn zzb() {
        zzhtn zzhtnVar = this.zzd;
        return zzhtnVar == null ? zzhtn.zze() : zzhtnVar;
    }

    public final zzhva zzc() {
        zzhva zzhvaVar = this.zze;
        return zzhvaVar == null ? zzhva.zzg() : zzhvaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzhtj();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhti(bArr);
    }

    public final /* synthetic */ void zzg(zzhtn zzhtnVar) {
        Objects.requireNonNull(zzhtnVar);
        this.zzd = zzhtnVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzh(zzhva zzhvaVar) {
        Objects.requireNonNull(zzhvaVar);
        this.zze = zzhvaVar;
        this.zzb |= 2;
    }
}

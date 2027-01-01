package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhwb extends zzihc implements zziij {
    private static final zzhwb zzd;
    private int zza;
    private String zzb = "";
    private zzhvj zzc;

    static {
        zzhwb zzhwbVar = new zzhwb();
        zzd = zzhwbVar;
        zzihc.zzbv(zzhwb.class, zzhwbVar);
    }

    private zzhwb() {
    }

    public static zzhwb zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhwb) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhwa zzd() {
        return (zzhwa) zzd.zzbn();
    }

    public static zzhwb zze() {
        return zzd;
    }

    public final String zza() {
        return this.zzb;
    }

    public final zzhvj zzb() {
        zzhvj zzhvjVar = this.zzc;
        return zzhvjVar == null ? zzhvj.zzg() : zzhvjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhwb();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhwa(bArr);
    }

    public final /* synthetic */ void zzg(String str) {
        Objects.requireNonNull(str);
        this.zzb = str;
    }

    public final /* synthetic */ void zzh(zzhvj zzhvjVar) {
        Objects.requireNonNull(zzhvjVar);
        this.zzc = zzhvjVar;
        this.zza |= 1;
    }
}

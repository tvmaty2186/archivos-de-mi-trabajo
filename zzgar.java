package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgar extends zzihc implements zziij {
    private static final zzgar zzf;
    private int zza;
    private zzihk zzb = zzihc.zzbD();
    private String zzc = "";
    private String zzd = "";
    private String zze = "";

    static {
        zzgar zzgarVar = new zzgar();
        zzf = zzgarVar;
        zzihc.zzbv(zzgar.class, zzgarVar);
    }

    private zzgar() {
    }

    public static zzgaq zza() {
        return (zzgaq) zzf.zzbn();
    }

    public final /* synthetic */ void zzb(zzgap zzgapVar) {
        Objects.requireNonNull(zzgapVar);
        zzihk zzihkVar = this.zzb;
        if (!zzihkVar.zza()) {
            this.zzb = zzihc.zzbE(zzihkVar);
        }
        this.zzb.zzi(zzgapVar.zza());
    }

    public final /* synthetic */ void zzc(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zza", "zzb", zzgao.zza, "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzgar();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzgaq(bArr);
    }
}

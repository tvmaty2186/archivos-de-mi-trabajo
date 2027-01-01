package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbaa extends zzihc implements zziij {
    private static final zzbaa zze;
    private int zza;
    private long zzb;
    private String zzc = "";
    private zzifx zzd = zzifx.zza;

    static {
        zzbaa zzbaaVar = new zzbaa();
        zze = zzbaaVar;
        zzihc.zzbv(zzbaa.class, zzbaaVar);
    }

    private zzbaa() {
    }

    public static zzbaa zzh() {
        return zze;
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final long zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return (this.zza & 2) != 0;
    }

    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzbaa();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzazz(bArr);
    }

    public final boolean zze() {
        return (this.zza & 4) != 0;
    }

    public final zzifx zzg() {
        return this.zzd;
    }
}

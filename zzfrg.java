package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfrg extends zzihc implements zziij {
    private static final zzfrg zzc;
    private int zza;
    private long zzb;

    static {
        zzfrg zzfrgVar = new zzfrg();
        zzc = zzfrgVar;
        zzihc.zzbv(zzfrg.class, zzfrgVar);
    }

    private zzfrg() {
    }

    public static zzfrf zza() {
        return (zzfrf) zzc.zzbn();
    }

    public final /* synthetic */ void zzb(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void zzd(int i2) {
        this.zza = i2 - 2;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0002", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzfrg();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzfrf(bArr);
    }
}

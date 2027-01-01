package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzilt extends zzihc implements zziij {
    private static final zzilt zzi;
    private int zza;
    private zzils zzb;
    private zzifx zzd;
    private zzifx zze;
    private int zzf;
    private zzifx zzg;
    private byte zzh = 2;
    private zziho zzc = zzihc.zzbN();

    static {
        zzilt zziltVar = new zzilt();
        zzi = zziltVar;
        zzihc.zzbv(zzilt.class, zziltVar);
    }

    private zzilt() {
        zzifx zzifxVar = zzifx.zza;
        this.zzd = zzifxVar;
        this.zze = zzifxVar;
        this.zzg = zzifxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte[] bArr = null;
        if (iOrdinal == 1) {
            this.zzh = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzi, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zza", "zzb", "zzc", zzill.class, "zzd", "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new zzilt();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new zzilq(bArr);
    }
}

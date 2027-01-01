package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzazq extends zzihc implements zziij {
    private static final zzazq zzf;
    private int zza;
    private zzifx zzb;
    private zzifx zzc;
    private zzifx zzd;
    private zzifx zze;

    static {
        zzazq zzazqVar = new zzazq();
        zzf = zzazqVar;
        zzihc.zzbv(zzazq.class, zzazqVar);
    }

    private zzazq() {
        zzifx zzifxVar = zzifx.zza;
        this.zzb = zzifxVar;
        this.zzc = zzifxVar;
        this.zzd = zzifxVar;
        this.zze = zzifxVar;
    }

    public static zzazq zze(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zzazq) zzihc.zzbW(zzf, bArr, zzigmVar);
    }

    public static zzazp zzg() {
        return (zzazp) zzf.zzbn();
    }

    public final zzifx zza() {
        return this.zzb;
    }

    public final zzifx zzb() {
        return this.zzc;
    }

    public final zzifx zzc() {
        return this.zzd;
    }

    public final zzifx zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzazq();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzazp(bArr);
    }

    public final /* synthetic */ void zzh(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 1;
        this.zzb = zzifxVar;
    }

    public final /* synthetic */ void zzi(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 2;
        this.zzc = zzifxVar;
    }

    public final /* synthetic */ void zzj(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 4;
        this.zzd = zzifxVar;
    }

    public final /* synthetic */ void zzk(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza |= 8;
        this.zze = zzifxVar;
    }
}

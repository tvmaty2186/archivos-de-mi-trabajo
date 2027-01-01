package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbep extends zzihc implements zziij {
    private static final zzbep zzc;
    private int zza;
    private zzaxn zzb;

    static {
        zzbep zzbepVar = new zzbep();
        zzc = zzbepVar;
        zzihc.zzbv(zzbep.class, zzbepVar);
    }

    private zzbep() {
    }

    public static zzbeo zza() {
        return (zzbeo) zzc.zzbn();
    }

    public final /* synthetic */ void zzb(zzaxn zzaxnVar) {
        Objects.requireNonNull(zzaxnVar);
        this.zzb = zzaxnVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0001\u0000\u0001\u0012\u0012\u0001\u0000\u0000\u0000\u0012ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzbep();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzbeo(bArr);
    }
}

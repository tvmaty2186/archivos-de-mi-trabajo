package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzilb extends zzihc implements zziij {
    private static final zzilb zzc;
    private int zza;
    private String zzb = "";

    static {
        zzilb zzilbVar = new zzilb();
        zzc = zzilbVar;
        zzihc.zzbv(zzilb.class, zzilbVar);
    }

    private zzilb() {
    }

    public static zzila zzc() {
        return (zzila) zzc.zzbn();
    }

    public final /* synthetic */ void zzd(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzilb();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzila(bArr);
    }
}

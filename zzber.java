package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzber extends zzihc implements zziij {
    private static final zzber zzd;
    private int zza;
    private zziho zzb = zzihc.zzbN();
    private zzbej zzc;

    static {
        zzber zzberVar = new zzber();
        zzd = zzberVar;
        zzihc.zzbv(zzber.class, zzberVar);
    }

    private zzber() {
    }

    public static zzbeq zza() {
        return (zzbeq) zzd.zzbn();
    }

    public final /* synthetic */ void zzb(zzbep zzbepVar) {
        Objects.requireNonNull(zzbepVar);
        zziho zzihoVar = this.zzb;
        if (!zzihoVar.zza()) {
            this.zzb = zzihc.zzbO(zzihoVar);
        }
        this.zzb.add(zzbepVar);
    }

    public final /* synthetic */ void zzc(zzbej zzbejVar) {
        Objects.requireNonNull(zzbejVar);
        this.zzc = zzbejVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zzb", zzbep.class, "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzber();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzbeq(bArr);
    }
}

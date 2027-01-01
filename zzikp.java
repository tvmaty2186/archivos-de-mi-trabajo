package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzikp extends zzihc implements zziij {
    private static final zzikp zzb;
    private zziho zza = zzihc.zzbN();

    static {
        zzikp zzikpVar = new zzikp();
        zzb = zzikpVar;
        zzihc.zzbv(zzikp.class, zzikpVar);
    }

    private zzikp() {
    }

    public static zziko zzc() {
        return (zziko) zzb.zzbn();
    }

    public final /* synthetic */ void zzd(zzikn zziknVar) {
        Objects.requireNonNull(zziknVar);
        zziho zzihoVar = this.zza;
        if (!zzihoVar.zza()) {
            this.zza = zzihc.zzbO(zzihoVar);
        }
        this.zza.add(zziknVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzikn.class});
        }
        if (iOrdinal == 3) {
            return new zzikp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zziko(bArr);
    }
}

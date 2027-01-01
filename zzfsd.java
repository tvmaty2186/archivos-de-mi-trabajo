package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfsd extends zzihc implements zziij {
    private static final zzfsd zzd;
    private int zza;
    private zziho zzb = zzihc.zzbN();
    private zzikh zzc;

    static {
        zzfsd zzfsdVar = new zzfsd();
        zzd = zzfsdVar;
        zzihc.zzbv(zzfsd.class, zzfsdVar);
    }

    private zzfsd() {
    }

    public static zzfsa zzb() {
        return (zzfsa) zzd.zzbn();
    }

    public final int zza() {
        return this.zzb.size();
    }

    public final /* synthetic */ void zzc(zzfsc zzfscVar) {
        Objects.requireNonNull(zzfscVar);
        zziho zzihoVar = this.zzb;
        if (!zzihoVar.zza()) {
            this.zzb = zzihc.zzbO(zzihoVar);
        }
        this.zzb.add(zzfscVar);
    }

    public final /* synthetic */ void zzd() {
        this.zzb = zzihc.zzbN();
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zzb", zzfsc.class, "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzfsd();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzfsa(bArr);
    }
}

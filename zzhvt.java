package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhvt extends zzihc implements zziij {
    private static final zzhvt zzc;
    private int zza;
    private zziho zzb = zzihc.zzbN();

    static {
        zzhvt zzhvtVar = new zzhvt();
        zzc = zzhvtVar;
        zzihc.zzbv(zzhvt.class, zzhvtVar);
    }

    private zzhvt() {
    }

    public static zzhvq zza() {
        return (zzhvq) zzc.zzbn();
    }

    public final /* synthetic */ void zzb(int i2) {
        this.zza = i2;
    }

    public final /* synthetic */ void zzc(zzhvs zzhvsVar) {
        Objects.requireNonNull(zzhvsVar);
        zziho zzihoVar = this.zzb;
        if (!zzihoVar.zza()) {
            this.zzb = zzihc.zzbO(zzihoVar);
        }
        this.zzb.add(zzhvsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzb", zzhvs.class});
        }
        if (iOrdinal == 3) {
            return new zzhvt();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhvq(bArr);
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhfv extends zzihc implements zziij {
    private static final zzhfv zzb;
    private zziho zza = zzihc.zzbN();

    static {
        zzhfv zzhfvVar = new zzhfv();
        zzb = zzhfvVar;
        zzihc.zzbv(zzhfv.class, zzhfvVar);
    }

    private zzhfv() {
    }

    public static zzhfs zzb() {
        return (zzhfs) zzb.zzbn();
    }

    public final int zza() {
        return this.zza.size();
    }

    public final /* synthetic */ void zzc(zzhfu zzhfuVar) {
        Objects.requireNonNull(zzhfuVar);
        zziho zzihoVar = this.zza;
        if (!zzihoVar.zza()) {
            this.zza = zzihc.zzbO(zzihoVar);
        }
        this.zza.add(zzhfuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzhfu.class});
        }
        if (iOrdinal == 3) {
            return new zzhfv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhfs(bArr);
    }
}

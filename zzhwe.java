package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class zzhwe extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhwe zzd;
    private String zzb = "";
    private zziho zzc = zzihc.zzbN();

    static {
        zzhwe zzhweVar = new zzhwe();
        zzd = zzhweVar;
        zzihc.zzbv(zzhwe.class, zzhweVar);
    }

    private zzhwe() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzb", "zzc", zzhvl.class});
        }
        if (iOrdinal == 3) {
            return new zzhwe();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhwd(bArr);
    }
}

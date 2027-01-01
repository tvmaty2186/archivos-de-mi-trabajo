package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhvx extends zzihc implements zziij {
    private static final zzhvx zzb;
    private String zza = "";

    static {
        zzhvx zzhvxVar = new zzhvx();
        zzb = zzhvxVar;
        zzihc.zzbv(zzhvx.class, zzhvxVar);
    }

    private zzhvx() {
    }

    public static zzhvx zzb(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhvx) zzihc.zzbU(zzb, zzifxVar, zzigmVar);
    }

    public static zzhvw zzc() {
        return (zzhvw) zzb.zzbn();
    }

    public static zzhvx zzd() {
        return zzb;
    }

    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new zzhvx();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhvw(bArr);
    }

    public final /* synthetic */ void zze(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }
}

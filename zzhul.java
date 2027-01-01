package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhul extends zzihc implements zziij {
    private static final zzhul zzd;
    private int zza;
    private zzhun zzb;
    private int zzc;

    static {
        zzhul zzhulVar = new zzhul();
        zzd = zzhulVar;
        zzihc.zzbv(zzhul.class, zzhulVar);
    }

    private zzhul() {
    }

    public static zzhul zzb(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhul) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhuk zzc() {
        return (zzhuk) zzd.zzbn();
    }

    public final zzhun zza() {
        zzhun zzhunVar = this.zzb;
        return zzhunVar == null ? zzhun.zzc() : zzhunVar;
    }

    public final /* synthetic */ void zzd(zzhun zzhunVar) {
        Objects.requireNonNull(zzhunVar);
        this.zzb = zzhunVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဉ\u0000\u0003\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhul();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhuk(bArr);
    }
}

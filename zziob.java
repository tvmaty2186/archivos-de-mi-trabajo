package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziob extends zzihc implements zziij {
    private static final zziob zzl;
    private int zza;
    private long zzd;
    private zziod zzi;
    private zziof zzj;
    private zzieb zzk;
    private zzifx zzb = zzifx.zza;
    private zzihk zzc = zzihc.zzbD();
    private zzihk zze = zzihc.zzbD();
    private zziho zzf = zzihc.zzbN();
    private String zzg = "";
    private zziho zzh = zzihc.zzbN();

    static {
        zziob zziobVar = new zziob();
        zzl = zziobVar;
        zzihc.zzbv(zziob.class, zziobVar);
    }

    private zziob() {
    }

    public static zziob zzc(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zziob) zzihc.zzbW(zzl, bArr, zzigmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzl, "\u0001\n\u0000\u0001\u0001\u000f\n\u0000\u0004\u0000\u0001'\u0002ဂ\u0001\u0003'\u0004\u001b\u0005ဉ\u0003\u0007ဈ\u0002\tဉ\u0004\n\u001a\rည\u0000\u000fဉ\u0005", new Object[]{"zza", "zzc", "zzd", "zze", "zzh", zzinq.class, "zzi", "zzg", "zzj", "zzf", "zzb", "zzk"});
        }
        if (iOrdinal == 3) {
            return new zziob();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzioa(bArr);
    }
}

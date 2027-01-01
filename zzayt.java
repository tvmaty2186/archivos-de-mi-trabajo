package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzayt extends zzihc implements zziij {
    private static final zzayt zze;
    private int zza;
    private long zzb = -1;
    private int zzc = 1000;
    private int zzd = 1000;

    static {
        zzayt zzaytVar = new zzayt();
        zze = zzaytVar;
        zzihc.zzbv(zzayt.class, zzaytVar);
    }

    private zzayt() {
    }

    public static zzays zza() {
        return (zzays) zze.zzbn();
    }

    public final /* synthetic */ void zzb(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    public final /* synthetic */ void zzc(zzazv zzazvVar) {
        this.zzc = zzazvVar.zza();
        this.zza |= 2;
    }

    public final /* synthetic */ void zzd(zzazv zzazvVar) {
        this.zzd = zzazvVar.zza();
        this.zza |= 4;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            zzihi zzihiVar = zzazu.zza;
            return zzihc.zzbx(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zza", "zzb", "zzc", zzihiVar, "zzd", zzihiVar});
        }
        if (iOrdinal == 3) {
            return new zzayt();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzays(bArr);
    }
}

package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdy extends zzfu implements zzhc {
    private static final zzdy zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        zzdy zzdyVar = new zzdy();
        zzb = zzdyVar;
        zzfu.zzB(zzdy.class, zzdyVar);
    }

    private zzdy() {
    }

    public static zzdx zza() {
        return (zzdx) zzb.zzp();
    }

    public static /* synthetic */ void zzc(zzdy zzdyVar, String str) {
        zzdyVar.zzd |= 4;
        zzdyVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzdy zzdyVar, String str) {
        str.getClass();
        zzdyVar.zzd |= 16;
        zzdyVar.zzi = str;
    }

    public static /* synthetic */ void zzf(zzdy zzdyVar, String str) {
        str.getClass();
        zzdyVar.zzd |= 32;
        zzdyVar.zzj = str;
    }

    public static /* synthetic */ void zzg(zzdy zzdyVar, String str) {
        str.getClass();
        zzdyVar.zzd |= 8;
        zzdyVar.zzh = str;
    }

    public static /* synthetic */ void zzh(zzdy zzdyVar, int i2) {
        zzdyVar.zzd |= 1;
        zzdyVar.zze = 24;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfu
    public final Object zzd(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfu.zzy(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i3 == 3) {
            return new zzdy();
        }
        zzdz zzdzVar = null;
        if (i3 == 4) {
            return new zzdx(zzdzVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}

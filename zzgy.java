package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgy extends zzqm implements zzrr {
    private static final zzgy zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        zzgy zzgyVar = new zzgy();
        zzb = zzgyVar;
        zzqm.zzz(zzgy.class, zzgyVar);
    }

    private zzgy() {
    }

    public static zzgx zza() {
        return (zzgx) zzb.zzp();
    }

    public static /* synthetic */ void zzd(zzgy zzgyVar, String str) {
        zzgyVar.zzd |= 2;
        zzgyVar.zzf = str;
    }

    public static /* synthetic */ void zze(zzgy zzgyVar, long j) {
        zzgyVar.zzd |= 4;
        zzgyVar.zzg = j;
    }

    public static /* synthetic */ void zzf(zzgy zzgyVar, int i2) {
        zzgyVar.zze = i2 - 2;
        zzgyVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzqm.zzw(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzgy();
        }
        zzhb zzhbVar = null;
        if (i3 == 4) {
            return new zzgx(zzhbVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}

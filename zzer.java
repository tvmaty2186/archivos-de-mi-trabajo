package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzer extends zzqm implements zzrr {
    private static final zzer zzb;
    private int zzd;
    private zzeq zze;
    private zzhl zzf;

    static {
        zzer zzerVar = new zzer();
        zzb = zzerVar;
        zzqm.zzz(zzer.class, zzerVar);
    }

    private zzer() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzqm.zzw(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new zzer();
        }
        zzez zzezVar = null;
        if (i3 == 4) {
            return new zzeo(zzezVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}

package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzey extends zzqm implements zzrr {
    private static final zzey zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzey zzeyVar = new zzey();
        zzb = zzeyVar;
        zzqm.zzz(zzey.class, zzeyVar);
    }

    private zzey() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzqm.zzw(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001", new Object[]{"zzd", "zze", zzel.zza, "zzf"});
        }
        if (i3 == 3) {
            return new zzey();
        }
        zzez zzezVar = null;
        if (i3 == 4) {
            return new zzex(zzezVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}

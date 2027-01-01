package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzoh extends zzqm implements zzrr {
    private static final zzoh zzb;
    private int zzd;
    private zzod zze;
    private zznx zzf;
    private zzof zzg;

    static {
        zzoh zzohVar = new zzoh();
        zzb = zzohVar;
        zzqm.zzz(zzoh.class, zzohVar);
    }

    private zzoh() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzqm.zzw(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzoh();
        }
        zzog zzogVar = null;
        if (i3 == 4) {
            return new zznv(zzogVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}

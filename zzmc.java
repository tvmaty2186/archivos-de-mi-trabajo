package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzmc extends zzqm implements zzrr {
    private static final zzmc zzb;
    private int zzd;
    private boolean zze;

    static {
        zzmc zzmcVar = new zzmc();
        zzb = zzmcVar;
        zzqm.zzz(zzmc.class, zzmcVar);
    }

    private zzmc() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzqm.zzw(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzmc();
        }
        zzmd zzmdVar = null;
        if (i3 == 4) {
            return new zzmb(zzmdVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}

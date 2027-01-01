package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhg extends zzqm implements zzrr {
    private static final zzhg zzb;

    static {
        zzhg zzhgVar = new zzhg();
        zzb = zzhgVar;
        zzqm.zzz(zzhg.class, zzhgVar);
    }

    private zzhg() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        zzhk zzhkVar = null;
        if (i3 == 2) {
            return zzqm.zzw(zzb, "\u0004\u0000", null);
        }
        if (i3 == 3) {
            return new zzhg();
        }
        if (i3 == 4) {
            return new zzhf(zzhkVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}

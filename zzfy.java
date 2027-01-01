package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfy extends zzqm implements zzrr {
    private static final zzfy zzb;

    static {
        zzfy zzfyVar = new zzfy();
        zzb = zzfyVar;
        zzqm.zzz(zzfy.class, zzfyVar);
    }

    private zzfy() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        zzfx zzfxVar = null;
        if (i3 == 2) {
            return zzqm.zzw(zzb, "\u0004\u0000", null);
        }
        if (i3 == 3) {
            return new zzfy();
        }
        if (i3 == 4) {
            return new zzfw(zzfxVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}

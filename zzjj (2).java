package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzjj implements zzfx {
    static final zzfx zza = new zzjj();

    private zzjj() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzfx
    public final boolean zza(int i2) {
        zzjk zzjkVar;
        if (i2 == 0) {
            zzjkVar = zzjk.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i2 == 1) {
            zzjkVar = zzjk.PURCHASES_UPDATED_ACTION;
        } else if (i2 != 2) {
            zzjkVar = i2 != 3 ? null : zzjk.ALTERNATIVE_BILLING_ACTION;
        } else {
            zzjkVar = zzjk.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        return zzjkVar != null;
    }
}

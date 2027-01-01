package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgao implements zzihi {
    static final zzihi zza = new zzgao();

    private zzgao() {
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    public final boolean zza(int i2) {
        zzgap zzgapVar;
        if (i2 != 1) {
            zzgapVar = i2 != 2 ? null : zzgap.BLOCKED_REASON_BACKGROUND;
        } else {
            zzgapVar = zzgap.BLOCKED_REASON_UNKNOWN;
        }
        return zzgapVar != null;
    }
}

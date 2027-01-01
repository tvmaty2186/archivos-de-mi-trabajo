package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public enum zzgap implements zzihg {
    BLOCKED_REASON_UNKNOWN(1),
    BLOCKED_REASON_BACKGROUND(2);

    private final int zzc;

    zzgap(int i2) {
        this.zzc = i2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzihg
    public final int zza() {
        return this.zzc;
    }
}

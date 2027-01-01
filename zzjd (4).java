package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzjd {
    private final zzjn zza;
    private final byte[] zzb;

    private zzjd(int i2) {
        byte[] bArr = new byte[i2];
        this.zzb = bArr;
        this.zza = zzjn.zzb(bArr);
    }

    public final zziy zza() {
        this.zza.zzb();
        return new zzjf(this.zzb);
    }

    public final zzjn zzb() {
        return this.zza;
    }
}

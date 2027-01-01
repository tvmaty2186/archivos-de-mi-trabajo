package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzew extends zzey {
    private int zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzew(byte[] bArr, int i2, int i3, boolean z, zzex zzexVar) {
        super(null);
        this.zzd = Integer.MAX_VALUE;
        this.zzb = 0;
    }

    public final int zza(int i2) throws zzgc {
        int i3 = this.zzd;
        this.zzd = 0;
        int i4 = this.zzb + this.zzc;
        this.zzb = i4;
        if (i4 <= 0) {
            this.zzc = 0;
            return i3;
        }
        this.zzc = i4;
        this.zzb = 0;
        return i3;
    }
}

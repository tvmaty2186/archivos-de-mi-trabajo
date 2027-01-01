package com.google.android.gms.internal.fido;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgz extends zzhb {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    public /* synthetic */ zzgz(byte[] bArr, int i2, int i3, boolean z, zzgy zzgyVar) {
        super(null);
        this.zze = Integer.MAX_VALUE;
        this.zzb = bArr;
        this.zzc = 0;
    }

    public final int zza(int i2) throws zzhd {
        int i3 = this.zze;
        this.zze = 0;
        int i4 = this.zzc + this.zzd;
        this.zzc = i4;
        if (i4 <= 0) {
            this.zzd = 0;
            return i3;
        }
        this.zzd = i4;
        this.zzc = 0;
        return i3;
    }
}

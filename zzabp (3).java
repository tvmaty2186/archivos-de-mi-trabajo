package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzabp extends zzabs {
    private final int zzc;
    private final int zzd;

    public zzabp(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzabt.zzt(i2, i2 + i3, bArr.length);
        this.zzc = i2;
        this.zzd = i3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabs, com.google.ads.interactivemedia.v3.internal.zzabt
    public final byte zza(int i2) {
        zzabt.zzs(i2, this.zzd);
        return ((zzabs) this).zza[this.zzc + i2];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabs, com.google.ads.interactivemedia.v3.internal.zzabt
    public final byte zzb(int i2) {
        return ((zzabs) this).zza[this.zzc + i2];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabs, com.google.ads.interactivemedia.v3.internal.zzabt
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabs
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabs, com.google.ads.interactivemedia.v3.internal.zzabt
    public final void zze(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(((zzabs) this).zza, this.zzc + i2, bArr, i3, i4);
    }
}

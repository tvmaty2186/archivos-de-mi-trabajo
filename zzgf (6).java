package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzgf {
    private final byte[] zza = new byte[256];
    private int zzb;
    private int zzc;

    public zzgf(byte[] bArr) {
        for (int i2 = 0; i2 < 256; i2++) {
            this.zza[i2] = (byte) i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            byte[] bArr2 = this.zza;
            byte b = bArr2[i4];
            i3 = (i3 + b + bArr[i4 % bArr.length]) & 255;
            bArr2[i4] = bArr2[i3];
            bArr2[i3] = b;
        }
        this.zzb = 0;
        this.zzc = 0;
    }

    public final void zza(byte[] bArr) {
        int i2 = this.zzb;
        int i3 = this.zzc;
        for (int i4 = 0; i4 < 256; i4++) {
            byte[] bArr2 = this.zza;
            i2 = (i2 + 1) & 255;
            byte b = bArr2[i2];
            i3 = (i3 + b) & 255;
            bArr2[i2] = bArr2[i3];
            bArr2[i3] = b;
            bArr[i4] = (byte) (bArr2[(bArr2[i2] + b) & 255] ^ bArr[i4]);
        }
        this.zzb = i2;
        this.zzc = i3;
    }
}

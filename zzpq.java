package com.google.android.gms.internal.consent_sdk;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzpq extends zzpv {
    final byte[] zza;
    final int zzb;
    int zzc;
    int zzd;

    public zzpq(int i2) {
        super(null);
        if (i2 < 0) {
            zg0.p("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i2, 20)];
        this.zza = bArr;
        this.zzb = bArr.length;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final int zzb() {
        throw null;
    }

    public final void zzc(byte b) {
        byte[] bArr = this.zza;
        int i2 = this.zzc;
        bArr[i2] = b;
        this.zzc = i2 + 1;
        this.zzd++;
    }

    public final void zzd(int i2) {
        int i3 = this.zzc;
        byte[] bArr = this.zza;
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >> 8);
        bArr[i3 + 2] = (byte) (i2 >> 16);
        bArr[i3 + 3] = (byte) (i2 >> 24);
        this.zzc = i3 + 4;
        this.zzd += 4;
    }

    public final void zze(long j) {
        int i2 = this.zzc;
        byte[] bArr = this.zza;
        bArr[i2] = (byte) j;
        bArr[i2 + 1] = (byte) (j >> 8);
        bArr[i2 + 2] = (byte) (j >> 16);
        bArr[i2 + 3] = (byte) (j >> 24);
        bArr[i2 + 4] = (byte) (j >> 32);
        bArr[i2 + 5] = (byte) (j >> 40);
        bArr[i2 + 6] = (byte) (j >> 48);
        bArr[i2 + 7] = (byte) (j >> 56);
        this.zzc = i2 + 8;
        this.zzd += 8;
    }

    public final void zzf(int i2) {
        if (zzpv.zzb) {
            long j = this.zzc;
            while (true) {
                int i3 = i2 & (-128);
                byte[] bArr = this.zza;
                if (i3 == 0) {
                    int i4 = this.zzc;
                    this.zzc = i4 + 1;
                    zzsw.zzn(bArr, i4, (byte) i2);
                    this.zzd += (int) (((long) this.zzc) - j);
                    return;
                }
                int i5 = this.zzc;
                this.zzc = i5 + 1;
                zzsw.zzn(bArr, i5, (byte) (i2 | 128));
                i2 >>>= 7;
            }
        } else {
            while (true) {
                int i6 = i2 & (-128);
                byte[] bArr2 = this.zza;
                if (i6 == 0) {
                    int i7 = this.zzc;
                    this.zzc = i7 + 1;
                    bArr2[i7] = (byte) i2;
                    this.zzd++;
                    return;
                }
                int i8 = this.zzc;
                this.zzc = i8 + 1;
                bArr2[i8] = (byte) (i2 | 128);
                this.zzd++;
                i2 >>>= 7;
            }
        }
    }

    public final void zzg(long j) {
        if (zzpv.zzb) {
            long j2 = this.zzc;
            while (true) {
                long j3 = j & (-128);
                int i2 = (int) j;
                byte[] bArr = this.zza;
                if (j3 == 0) {
                    int i3 = this.zzc;
                    this.zzc = i3 + 1;
                    zzsw.zzn(bArr, i3, (byte) i2);
                    this.zzd += (int) (((long) this.zzc) - j2);
                    return;
                }
                int i4 = this.zzc;
                this.zzc = i4 + 1;
                zzsw.zzn(bArr, i4, (byte) (i2 | 128));
                j >>>= 7;
            }
        } else {
            while (true) {
                long j4 = j & (-128);
                int i5 = (int) j;
                byte[] bArr2 = this.zza;
                if (j4 == 0) {
                    int i6 = this.zzc;
                    this.zzc = i6 + 1;
                    bArr2[i6] = (byte) i5;
                    this.zzd++;
                    return;
                }
                int i7 = this.zzc;
                this.zzc = i7 + 1;
                bArr2[i7] = (byte) (i5 | 128);
                this.zzd++;
                j >>>= 7;
            }
        }
    }
}

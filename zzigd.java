package com.google.android.gms.internal.ads;

import defpackage.jl5;
import defpackage.zg0;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzigd extends zzigh {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    public zzigd(byte[] bArr, int i2, int i3, zzige zzigeVar) {
        super(null);
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            Locale locale = Locale.US;
            zg0.p(jl5.e(length, i3, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.zzb = bArr;
        this.zzd = 0;
        this.zzc = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzifo
    public final void zza(byte[] bArr, int i2, int i3) throws IOException {
        zzv(bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzb(int i2, int i3) throws IOException {
        zzr((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzc(int i2, int i3) throws IOException {
        zzr(i2 << 3);
        zzq(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzd(int i2, int i3) throws IOException {
        zzr(i2 << 3);
        zzr(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zze(int i2, int i3) throws IOException {
        zzr((i2 << 3) | 5);
        zzs(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzf(int i2, long j) throws IOException {
        zzr(i2 << 3);
        zzt(j);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzg(int i2, long j) throws IOException {
        zzr((i2 << 3) | 1);
        zzu(j);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzh(int i2, boolean z) throws IOException {
        zzr(i2 << 3);
        zzp(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzi(int i2, String str) throws IOException {
        zzr((i2 << 3) | 2);
        zzw(str);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzj(int i2, zzifx zzifxVar) throws IOException {
        zzr((i2 << 3) | 2);
        zzk(zzifxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzk(zzifx zzifxVar) throws IOException {
        zzr(zzifxVar.zzb());
        zzifxVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzl(byte[] bArr, int i2, int i3) throws IOException {
        zzr(i3);
        zzv(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzm(int i2, zziii zziiiVar) throws IOException {
        zzr(11);
        zzd(2, i2);
        zzr(26);
        zzo(zziiiVar);
        zzr(12);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzn(int i2, zzifx zzifxVar) throws IOException {
        zzr(11);
        zzd(2, i2);
        zzj(3, zzifxVar);
        zzr(12);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzo(zziii zziiiVar) throws IOException {
        zzr(zziiiVar.zzbr());
        zziiiVar.zzcY(this);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzp(byte b) throws IOException {
        int i2 = this.zzd;
        try {
            int i3 = i2 + 1;
            try {
                this.zzb[i2] = b;
                this.zzd = i3;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i2 = i3;
                throw new zzigf(i2, this.zzc, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzq(int i2) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i2 >= 0) {
            zzr(i2);
            return;
        }
        int i3 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            long j = i2;
            int i4 = i3 + 1;
            try {
                bArr[i3] = (byte) (((int) j) | 128);
                int i5 = i3 + 2;
                try {
                    bArr[i4] = (byte) (((int) (j >>> 7)) | 128);
                    int i6 = i3 + 3;
                    bArr[i5] = (byte) (((int) (j >>> 14)) | 128);
                    i5 = i3 + 4;
                    bArr[i6] = (byte) (((int) (j >>> 21)) | 128);
                    int i7 = i3 + 5;
                    bArr[i5] = (byte) (((int) (j >>> 28)) | 128);
                    int i8 = i3 + 6;
                    try {
                        bArr[i7] = -1;
                        int i9 = i3 + 7;
                        bArr[i8] = -1;
                        i8 = i3 + 8;
                        bArr[i9] = -1;
                        i4 = i3 + 9;
                        bArr[i8] = -1;
                        i3 += 10;
                        bArr[i4] = 1;
                        this.zzd = i3;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i8;
                        throw new zzigf(i3, this.zzc, 10, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i3 = i5;
                }
            } catch (IndexOutOfBoundsException e3) {
                i3 = i4;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzr(int i2) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.zzd;
        int i4 = i2 & (-128);
        byte[] bArr = this.zzb;
        try {
            if (i4 == 0) {
                int i5 = i3 + 1;
                bArr[i3] = (byte) i2;
                this.zzd = i5;
                return;
            }
            int i6 = i3 + 1;
            bArr[i3] = (byte) (i2 | 128);
            int i7 = i2 >>> 7;
            try {
                if ((i7 & (-128)) == 0) {
                    int i8 = i3 + 2;
                    bArr[i6] = (byte) i7;
                    this.zzd = i8;
                    return;
                }
                int i9 = i3 + 2;
                try {
                    bArr[i6] = (byte) (i7 | 128);
                    int i10 = i2 >>> 14;
                    if ((i10 & (-128)) == 0) {
                        int i11 = i3 + 3;
                        bArr[i9] = (byte) i10;
                        this.zzd = i11;
                        return;
                    }
                    int i12 = i3 + 3;
                    try {
                        bArr[i9] = (byte) (i10 | 128);
                        int i13 = i2 >>> 21;
                        if ((i13 & (-128)) == 0) {
                            int i14 = i3 + 4;
                            bArr[i12] = (byte) i13;
                            this.zzd = i14;
                            return;
                        } else {
                            i9 = i3 + 4;
                            bArr[i12] = (byte) (i13 | 128);
                            int i15 = i3 + 5;
                            bArr[i9] = (byte) (i2 >>> 28);
                            this.zzd = i15;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i4 = i12;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i4 = i9;
                }
                throw new zzigf(i4, this.zzc, 1, indexOutOfBoundsException);
            } catch (IndexOutOfBoundsException e3) {
                i4 = i2;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzs(int i2) throws IOException {
        int i3 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            bArr[i3] = (byte) i2;
            bArr[i3 + 1] = (byte) (i2 >> 8);
            bArr[i3 + 2] = (byte) (i2 >> 16);
            bArr[i3 + 3] = (byte) (i2 >> 24);
            this.zzd = i3 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzigf(i3, this.zzc, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzt(long j) throws IOException {
        long j2 = j & (-128);
        int i2 = this.zzd;
        byte[] bArr = this.zzb;
        try {
            if (j2 == 0) {
                bArr[i2] = (byte) j;
                this.zzd = i2 + 1;
                return;
            }
            bArr[i2] = (byte) (((int) j) | 128);
            int i3 = i2 + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i4 = (int) j3;
            if (j4 == 0) {
                bArr[i3] = (byte) i4;
                this.zzd = i2 + 2;
                return;
            }
            bArr[i3] = (byte) (i4 | 128);
            int i5 = i2 + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i6 = (int) j5;
            if (j6 == 0) {
                bArr[i5] = (byte) i6;
                this.zzd = i2 + 3;
                return;
            }
            bArr[i5] = (byte) (i6 | 128);
            int i7 = i2 + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i8 = (int) j7;
            if (j8 == 0) {
                bArr[i7] = (byte) i8;
                this.zzd = i2 + 4;
                return;
            }
            bArr[i7] = (byte) (i8 | 128);
            int i9 = i2 + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i10 = (int) j9;
            if (j10 == 0) {
                bArr[i9] = (byte) i10;
                this.zzd = i2 + 5;
                return;
            }
            bArr[i9] = (byte) (i10 | 128);
            int i11 = i2 + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i12 = (int) j11;
            if (j12 == 0) {
                bArr[i11] = (byte) i12;
                this.zzd = i2 + 6;
                return;
            }
            bArr[i11] = (byte) (i12 | 128);
            int i13 = i2 + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i14 = (int) j13;
            if (j14 == 0) {
                bArr[i13] = (byte) i14;
                this.zzd = i2 + 7;
                return;
            }
            bArr[i13] = (byte) (i14 | 128);
            int i15 = i2 + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i16 = (int) j15;
            if (j16 == 0) {
                bArr[i15] = (byte) i16;
                this.zzd = i2 + 8;
                return;
            }
            bArr[i15] = (byte) (i16 | 128);
            int i17 = i2 + 8;
            long j17 = j >>> 56;
            int i18 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i17] = (byte) i18;
                this.zzd = i2 + 9;
            } else {
                bArr[i17] = (byte) (i18 | 128);
                bArr[i2 + 9] = (byte) (j >>> 63);
                this.zzd = i2 + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new zzigf(i2, this.zzc, 1, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzu(long j) throws IOException {
        int i2 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            bArr[i2] = (byte) j;
            bArr[i2 + 1] = (byte) (j >> 8);
            bArr[i2 + 2] = (byte) (j >> 16);
            bArr[i2 + 3] = (byte) (j >> 24);
            bArr[i2 + 4] = (byte) (j >> 32);
            bArr[i2 + 5] = (byte) (j >> 40);
            bArr[i2 + 6] = (byte) (j >> 48);
            bArr[i2 + 7] = (byte) (j >> 56);
            this.zzd = i2 + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzigf(i2, this.zzc, 8, e);
        }
    }

    public final void zzv(byte[] bArr, int i2, int i3) throws IOException {
        try {
            System.arraycopy(bArr, i2, this.zzb, this.zzd, i3);
            this.zzd += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new zzigf(this.zzd, this.zzc, i3, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzw(String str) throws IOException {
        int i2 = zzijw.zza;
        int i3 = this.zzd;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i4 = i3 + iNumberOfLeadingZeros;
            this.zzd = i4;
            byte[] bArr = this.zzb;
            int iZzd = (zzijw.zzd(str, bArr, i4, bArr.length - i4) - i3) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(iZzd) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i4, bArr, i3 + iNumberOfLeadingZeros2, iZzd);
            }
            this.zzd = i3;
            zzr(iZzd);
            this.zzd = i3 + iNumberOfLeadingZeros2 + iZzd;
        } catch (IndexOutOfBoundsException e) {
            throw new zzigf(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzx() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final int zzy() {
        return this.zzc - this.zzd;
    }
}

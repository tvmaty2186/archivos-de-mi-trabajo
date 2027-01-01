package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.yz0;
import defpackage.zg0;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzigg extends zzigh {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;
    private int zze;
    private final OutputStream zzf;

    public zzigg(OutputStream outputStream, int i2) {
        super(null);
        if (outputStream == null) {
            j2b.o("out");
            throw null;
        }
        this.zzf = outputStream;
        if (i2 < 0) {
            zg0.p("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i2, 20)];
        this.zzb = bArr;
        this.zzc = bArr.length;
    }

    private final void zzH(int i2) throws IOException {
        if (this.zzc - this.zzd < i2) {
            zzI();
        }
    }

    private final void zzI() throws IOException {
        this.zzf.write(this.zzb, 0, this.zzd);
        this.zzd = 0;
    }

    public final void zzA(long j) {
        int i2 = this.zzd;
        int i3 = i2 + 1;
        long j2 = j & (-128);
        int i4 = (int) j;
        int i5 = this.zze;
        byte[] bArr = this.zzb;
        if (j2 == 0) {
            bArr[i2] = (byte) i4;
            this.zzd = i3;
            this.zze = i5 + 1;
            return;
        }
        int i6 = i2 + 2;
        bArr[i2] = (byte) (i4 | 128);
        long j3 = j >>> 7;
        long j4 = j3 & (-128);
        int i7 = (int) j3;
        if (j4 == 0) {
            bArr[i3] = (byte) i7;
            this.zzd = i6;
            this.zze = i5 + 2;
            return;
        }
        int i8 = i2 + 3;
        bArr[i3] = (byte) (i7 | 128);
        long j5 = j >>> 14;
        long j6 = j5 & (-128);
        int i9 = (int) j5;
        if (j6 == 0) {
            bArr[i6] = (byte) i9;
            this.zzd = i8;
            this.zze = i5 + 3;
            return;
        }
        int i10 = i2 + 4;
        bArr[i6] = (byte) (i9 | 128);
        long j7 = j >>> 21;
        long j8 = j7 & (-128);
        int i11 = (int) j7;
        if (j8 == 0) {
            bArr[i8] = (byte) i11;
            this.zzd = i10;
            this.zze = i5 + 4;
            return;
        }
        int i12 = i2 + 5;
        bArr[i8] = (byte) (i11 | 128);
        long j9 = j >>> 28;
        int i13 = (int) j9;
        if ((j9 & (-128)) == 0) {
            bArr[i10] = (byte) i13;
            this.zzd = i12;
            this.zze = i5 + 5;
            return;
        }
        int i14 = i2 + 6;
        bArr[i10] = (byte) (i13 | 128);
        long j10 = j >>> 35;
        int i15 = (int) j10;
        if ((j10 & (-128)) == 0) {
            bArr[i12] = (byte) i15;
            this.zzd = i14;
            this.zze = i5 + 6;
            return;
        }
        int i16 = i2 + 7;
        bArr[i12] = (byte) (i15 | 128);
        long j11 = j >>> 42;
        long j12 = j11 & (-128);
        int i17 = (int) j11;
        if (j12 == 0) {
            bArr[i14] = (byte) i17;
            this.zzd = i16;
            this.zze = i5 + 7;
            return;
        }
        int i18 = i2 + 8;
        bArr[i14] = (byte) (i17 | 128);
        long j13 = j >>> 49;
        long j14 = j13 & (-128);
        int i19 = (int) j13;
        if (j14 == 0) {
            bArr[i16] = (byte) i19;
            this.zzd = i18;
            this.zze = i5 + 8;
            return;
        }
        int i20 = i2 + 9;
        bArr[i16] = (byte) (i19 | 128);
        long j15 = j >>> 56;
        long j16 = j15 & (-128);
        int i21 = (int) j15;
        if (j16 == 0) {
            bArr[i18] = (byte) i21;
            this.zzd = i20;
            this.zze = i5 + 9;
        } else {
            bArr[i18] = (byte) (i21 | 128);
            bArr[i20] = (byte) (j >>> 63);
            this.zzd = i2 + 10;
            this.zze = i5 + 10;
        }
    }

    public final void zzB(int i2) {
        int i3 = this.zzd;
        byte[] bArr = this.zzb;
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >> 8);
        bArr[i3 + 2] = (byte) (i2 >> 16);
        bArr[i3 + 3] = (byte) (i2 >> 24);
        this.zzd = i3 + 4;
        this.zze += 4;
    }

    public final void zzC(long j) {
        int i2 = this.zzd;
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
        this.zze += 8;
    }

    public final void zzD(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.zzc;
        int i5 = this.zzd;
        int i6 = i4 - i5;
        byte[] bArr2 = this.zzb;
        if (i6 >= i3) {
            System.arraycopy(bArr, i2, bArr2, i5, i3);
            this.zzd += i3;
            this.zze += i3;
            return;
        }
        System.arraycopy(bArr, i2, bArr2, i5, i6);
        int i7 = i2 + i6;
        this.zzd = i4;
        this.zze += i6;
        zzI();
        int i8 = i3 - i6;
        if (i8 <= i4) {
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            this.zzd = i8;
        } else {
            this.zzf.write(bArr, i7, i8);
        }
        this.zze += i8;
    }

    @Override // com.google.android.gms.internal.ads.zzifo
    public final void zza(byte[] bArr, int i2, int i3) throws IOException {
        zzD(bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzb(int i2, int i3) throws IOException {
        zzr((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzc(int i2, int i3) throws IOException {
        zzH(20);
        zzz(i2 << 3);
        if (i3 >= 0) {
            zzz(i3);
        } else {
            zzA(i3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzd(int i2, int i3) throws IOException {
        zzH(20);
        zzz(i2 << 3);
        zzz(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zze(int i2, int i3) throws IOException {
        zzH(14);
        zzz((i2 << 3) | 5);
        zzB(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzf(int i2, long j) throws IOException {
        zzH(20);
        zzz(i2 << 3);
        zzA(j);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzg(int i2, long j) throws IOException {
        zzH(18);
        zzz((i2 << 3) | 1);
        zzC(j);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzh(int i2, boolean z) throws IOException {
        zzH(11);
        zzz(i2 << 3);
        zzv(z ? (byte) 1 : (byte) 0);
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
        zzD(bArr, 0, i3);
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
        if (this.zzd == this.zzc) {
            zzI();
        }
        zzv(b);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzq(int i2) throws IOException {
        if (i2 >= 0) {
            zzr(i2);
        } else {
            zzt(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzr(int i2) throws IOException {
        zzH(5);
        zzz(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzs(int i2) throws IOException {
        zzH(4);
        zzB(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzt(long j) throws IOException {
        zzH(10);
        zzA(j);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzu(long j) throws IOException {
        zzH(8);
        zzC(j);
    }

    public final void zzv(byte b) {
        byte[] bArr = this.zzb;
        int i2 = this.zzd;
        bArr[i2] = b;
        this.zzd = i2 + 1;
        this.zze++;
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzw(String str) throws IOException {
        int iZzc;
        int length = str.length() * 3;
        int iA = yz0.a(length, 9, 352) >>> 6;
        int i2 = iA + length;
        int i3 = this.zzc;
        if (i2 > i3) {
            byte[] bArr = new byte[length];
            int iZzd = zzijw.zzd(str, bArr, 0, length);
            zzr(iZzd);
            zzD(bArr, 0, iZzd);
            return;
        }
        if (i2 > i3 - this.zzd) {
            zzI();
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(str.length()) * 9;
        int i4 = this.zzd;
        int i5 = (352 - iNumberOfLeadingZeros) >>> 6;
        try {
            if (i5 == iA) {
                int i6 = i4 + i5;
                this.zzd = i6;
                int iZzd2 = zzijw.zzd(str, this.zzb, i6, i3 - i6);
                this.zzd = i4;
                iZzc = (iZzd2 - i4) - i5;
                zzz(iZzc);
                this.zzd = iZzd2;
            } else {
                iZzc = zzijw.zzc(str);
                zzz(iZzc);
                this.zzd = zzijw.zzd(str, this.zzb, this.zzd, iZzc);
            }
            this.zze += iZzc;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new zzigf(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final void zzx() throws IOException {
        if (this.zzd > 0) {
            zzI();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    public final int zzy() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    public final void zzz(int i2) {
        int i3 = this.zzd;
        int i4 = i3 + 1;
        int i5 = i2 & (-128);
        int i6 = this.zze;
        byte[] bArr = this.zzb;
        if (i5 == 0) {
            bArr[i3] = (byte) i2;
            this.zzd = i4;
            this.zze = i6 + 1;
            return;
        }
        int i7 = i3 + 2;
        bArr[i3] = (byte) (i2 | 128);
        int i8 = i2 >>> 7;
        if ((i8 & (-128)) == 0) {
            bArr[i4] = (byte) i8;
            this.zzd = i7;
            this.zze = i6 + 2;
            return;
        }
        int i9 = i3 + 3;
        bArr[i4] = (byte) (i8 | 128);
        int i10 = i2 >>> 14;
        if ((i10 & (-128)) == 0) {
            bArr[i7] = (byte) i10;
            this.zzd = i9;
            this.zze = i6 + 3;
            return;
        }
        int i11 = i3 + 4;
        bArr[i7] = (byte) (i10 | 128);
        int i12 = i2 >>> 21;
        if ((i12 & (-128)) == 0) {
            bArr[i9] = (byte) i12;
            this.zzd = i11;
            this.zze = i6 + 4;
        } else {
            bArr[i9] = (byte) (i12 | 128);
            bArr[i11] = (byte) (i2 >>> 28);
            this.zzd = i3 + 5;
            this.zze = i6 + 5;
        }
    }
}

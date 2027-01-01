package com.google.android.gms.internal.pal;

import defpackage.j2b;
import defpackage.m53;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzace extends zzach {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    public zzace(byte[] bArr, int i2, int i3) {
        super(null);
        if (bArr == null) {
            j2b.o("buffer");
            throw null;
        }
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            m53.j("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(length), 0, Integer.valueOf(i3)});
            throw null;
        }
        this.zzb = bArr;
        this.zzd = 0;
        this.zzc = i3;
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final int zza() {
        return this.zzc - this.zzd;
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzb(byte b) throws IOException {
        try {
            byte[] bArr = this.zzb;
            int i2 = this.zzd;
            this.zzd = i2 + 1;
            bArr[i2] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new zzacf(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e);
        }
    }

    public final void zzc(byte[] bArr, int i2, int i3) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.zzb, this.zzd, i3);
            this.zzd += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new zzacf(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), Integer.valueOf(i3)), e);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzd(int i2, boolean z) throws IOException {
        zzq(i2 << 3);
        zzb(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zze(int i2, zzaby zzabyVar) throws IOException {
        zzq((i2 << 3) | 2);
        zzq(zzabyVar.zzd());
        zzabyVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzf(int i2, int i3) throws IOException {
        zzq((i2 << 3) | 5);
        zzg(i3);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzg(int i2) throws IOException {
        try {
            byte[] bArr = this.zzb;
            int i3 = this.zzd;
            int i4 = i3 + 1;
            this.zzd = i4;
            bArr[i3] = (byte) (i2 & 255);
            int i5 = i3 + 2;
            this.zzd = i5;
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            int i6 = i3 + 3;
            this.zzd = i6;
            bArr[i5] = (byte) ((i2 >> 16) & 255);
            this.zzd = i3 + 4;
            bArr[i6] = (byte) ((i2 >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzacf(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzh(int i2, long j) throws IOException {
        zzq((i2 << 3) | 1);
        zzi(j);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzi(long j) throws IOException {
        try {
            byte[] bArr = this.zzb;
            int i2 = this.zzd;
            int i3 = i2 + 1;
            this.zzd = i3;
            bArr[i2] = (byte) (((int) j) & 255);
            int i4 = i2 + 2;
            this.zzd = i4;
            bArr[i3] = (byte) (((int) (j >> 8)) & 255);
            int i5 = i2 + 3;
            this.zzd = i5;
            bArr[i4] = (byte) (((int) (j >> 16)) & 255);
            int i6 = i2 + 4;
            this.zzd = i6;
            bArr[i5] = (byte) (((int) (j >> 24)) & 255);
            int i7 = i2 + 5;
            this.zzd = i7;
            bArr[i6] = (byte) (((int) (j >> 32)) & 255);
            int i8 = i2 + 6;
            this.zzd = i8;
            bArr[i7] = (byte) (((int) (j >> 40)) & 255);
            int i9 = i2 + 7;
            this.zzd = i9;
            bArr[i8] = (byte) (((int) (j >> 48)) & 255);
            this.zzd = i2 + 8;
            bArr[i9] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzacf(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzj(int i2, int i3) throws IOException {
        zzq(i2 << 3);
        zzk(i3);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzk(int i2) throws IOException {
        if (i2 >= 0) {
            zzq(i2);
        } else {
            zzs(i2);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzl(byte[] bArr, int i2, int i3) throws IOException {
        zzc(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzm(int i2, String str) throws IOException {
        zzq((i2 << 3) | 2);
        zzn(str);
    }

    public final void zzn(String str) throws IOException {
        int i2 = this.zzd;
        try {
            int iZzA = zzach.zzA(str.length() * 3);
            int iZzA2 = zzach.zzA(str.length());
            if (iZzA2 != iZzA) {
                zzq(zzafx.zzc(str));
                byte[] bArr = this.zzb;
                int i3 = this.zzd;
                this.zzd = zzafx.zzb(str, bArr, i3, this.zzc - i3);
                return;
            }
            int i4 = i2 + iZzA2;
            this.zzd = i4;
            int iZzb = zzafx.zzb(str, this.zzb, i4, this.zzc - i4);
            this.zzd = i2;
            zzq((iZzb - i2) - iZzA2);
            this.zzd = iZzb;
        } catch (zzafw e) {
            this.zzd = i2;
            zzE(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzacf(e2);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzo(int i2, int i3) throws IOException {
        zzq((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzp(int i2, int i3) throws IOException {
        zzq(i2 << 3);
        zzq(i3);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzq(int i2) throws IOException {
        while (true) {
            int i3 = i2 & (-128);
            byte[] bArr = this.zzb;
            if (i3 == 0) {
                int i4 = this.zzd;
                this.zzd = i4 + 1;
                bArr[i4] = (byte) i2;
                return;
            } else {
                try {
                    int i5 = this.zzd;
                    this.zzd = i5 + 1;
                    bArr[i5] = (byte) ((i2 & 127) | 128);
                    i2 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzacf(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e);
                }
            }
            throw new zzacf(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzr(int i2, long j) throws IOException {
        zzq(i2 << 3);
        zzs(j);
    }

    @Override // com.google.android.gms.internal.pal.zzach
    public final void zzs(long j) throws IOException {
        if (!zzach.zzc || this.zzc - this.zzd < 10) {
            while (true) {
                long j2 = j & (-128);
                byte[] bArr = this.zzb;
                if (j2 == 0) {
                    int i2 = this.zzd;
                    this.zzd = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    try {
                        int i3 = this.zzd;
                        this.zzd = i3 + 1;
                        bArr[i3] = (byte) ((((int) j) & 127) | 128);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zzacf(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e);
                    }
                }
                throw new zzacf(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e);
            }
        }
        while (true) {
            long j3 = j & (-128);
            byte[] bArr2 = this.zzb;
            if (j3 == 0) {
                int i4 = this.zzd;
                this.zzd = i4 + 1;
                zzafs.zzn(bArr2, i4, (byte) j);
                return;
            } else {
                int i5 = this.zzd;
                this.zzd = i5 + 1;
                zzafs.zzn(bArr2, i5, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
        }
    }
}

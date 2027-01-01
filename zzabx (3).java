package com.google.ads.interactivemedia.v3.internal;

import defpackage.jl5;
import defpackage.zg0;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzabx extends zzabz {
    private final byte[] zzc;
    private final int zzd;
    private int zze;

    public zzabx(byte[] bArr, int i2, int i3) {
        super(null);
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            Locale locale = Locale.US;
            zg0.p(jl5.e(length, i3, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.zzc = bArr;
        this.zze = 0;
        this.zzd = i3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zza(int i2, int i3) throws IOException {
        zzn((i2 << 3) | i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzb(int i2, int i3) throws IOException {
        zzn(i2 << 3);
        zzm(i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzc(int i2, int i3) throws IOException {
        zzn(i2 << 3);
        zzn(i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzd(int i2, int i3) throws IOException {
        zzn((i2 << 3) | 5);
        zzo(i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zze(int i2, long j) throws IOException {
        zzn(i2 << 3);
        zzp(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzf(int i2, long j) throws IOException {
        zzn((i2 << 3) | 1);
        zzq(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzg(int i2, boolean z) throws IOException {
        zzn(i2 << 3);
        zzl(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzh(int i2, String str) throws IOException {
        zzn((i2 << 3) | 2);
        zzt(str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzi(int i2, zzabt zzabtVar) throws IOException {
        zzn((i2 << 3) | 2);
        zzn(zzabtVar.zzc());
        zzabtVar.zzj(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzj(int i2, zzadx zzadxVar) throws IOException {
        zzn(11);
        zzc(2, i2);
        zzn(26);
        zzn(zzadxVar.zzaB());
        zzadxVar.zzaA(this);
        zzn(12);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzk(int i2, zzabt zzabtVar) throws IOException {
        zzn(11);
        zzc(2, i2);
        zzi(3, zzabtVar);
        zzn(12);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzl(byte b) throws IOException {
        int i2 = this.zze;
        try {
            int i3 = i2 + 1;
            try {
                this.zzc[i2] = b;
                this.zze = i3;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i2 = i3;
                throw new zzaby(i2, this.zzd, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzm(int i2) throws IOException {
        if (i2 >= 0) {
            zzn(i2);
        } else {
            zzp(i2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzn(int i2) throws IOException {
        int i3;
        int i4 = this.zze;
        while (true) {
            int i5 = i2 & (-128);
            byte[] bArr = this.zzc;
            if (i5 == 0) {
                i3 = i4 + 1;
                bArr[i4] = (byte) i2;
                this.zze = i3;
                return;
            } else {
                i3 = i4 + 1;
                try {
                    bArr[i4] = (byte) (i2 | 128);
                    i2 >>>= 7;
                    i4 = i3;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzaby(i3, this.zzd, 1, e);
                }
            }
            throw new zzaby(i3, this.zzd, 1, e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzo(int i2) throws IOException {
        int i3 = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i3] = (byte) i2;
            bArr[i3 + 1] = (byte) (i2 >> 8);
            bArr[i3 + 2] = (byte) (i2 >> 16);
            bArr[i3 + 3] = (byte) (i2 >> 24);
            this.zze = i3 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzaby(i3, this.zzd, 4, e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzp(long j) throws IOException {
        byte[] bArr;
        int i2;
        int i3;
        byte[] bArr2;
        boolean z = zzabz.zzd;
        int i4 = this.zze;
        if (!z || this.zzd - i4 < 10) {
            while (true) {
                long j2 = j & (-128);
                bArr = this.zzc;
                if (j2 == 0) {
                    break;
                }
                int i5 = i4 + 1;
                try {
                    bArr[i4] = (byte) (((int) j) | 128);
                    j >>>= 7;
                    i4 = i5;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i2 = i5;
                }
                throw new zzaby(i2, this.zzd, 1, e);
            }
            i2 = i4 + 1;
            try {
                bArr[i4] = (byte) j;
                i3 = i2;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                bArr2 = this.zzc;
                if (j3 == 0) {
                    break;
                }
                zzafe.zzp(bArr2, i4, (byte) (((int) j) | 128));
                j >>>= 7;
                i4++;
            }
            i3 = i4 + 1;
            zzafe.zzp(bArr2, i4, (byte) j);
        }
        this.zze = i3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzq(long j) throws IOException {
        int i2 = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i2] = (byte) j;
            bArr[i2 + 1] = (byte) (j >> 8);
            bArr[i2 + 2] = (byte) (j >> 16);
            bArr[i2 + 3] = (byte) (j >> 24);
            bArr[i2 + 4] = (byte) (j >> 32);
            bArr[i2 + 5] = (byte) (j >> 40);
            bArr[i2 + 6] = (byte) (j >> 48);
            bArr[i2 + 7] = (byte) (j >> 56);
            this.zze = i2 + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzaby(i2, this.zzd, 8, e);
        }
    }

    public final void zzr(byte[] bArr, int i2, int i3) throws IOException {
        try {
            System.arraycopy(bArr, i2, this.zzc, this.zze, i3);
            this.zze += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new zzaby(this.zze, this.zzd, i3, e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final void zzs(byte[] bArr, int i2, int i3) throws IOException {
        zzr(bArr, 0, i3);
    }

    public final void zzt(String str) throws IOException {
        int i2 = this.zze;
        try {
            int iZzv = zzabz.zzv(str.length() * 3);
            int iZzv2 = zzabz.zzv(str.length());
            if (iZzv2 != iZzv) {
                zzn(zzafh.zzb(str));
                byte[] bArr = this.zzc;
                int i3 = this.zze;
                this.zze = zzafh.zzc(str, bArr, i3, this.zzd - i3);
                return;
            }
            int i4 = i2 + iZzv2;
            this.zze = i4;
            int iZzc = zzafh.zzc(str, this.zzc, i4, this.zzd - i4);
            this.zze = i2;
            zzn((iZzc - i2) - iZzv2);
            this.zze = iZzc;
        } catch (zzafg e) {
            this.zze = i2;
            zzz(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzaby(e2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabz
    public final int zzu() {
        return this.zzd - this.zze;
    }
}

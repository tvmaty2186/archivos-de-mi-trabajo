package com.google.android.gms.internal.play_billing;

import defpackage.jl5;
import defpackage.zg0;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzez extends zzfc {
    private final byte[] zzc;
    private final int zzd;
    private int zze;

    public zzez(byte[] bArr, int i2, int i3) {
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

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final int zza() {
        return this.zzd - this.zze;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzb(byte b) throws IOException {
        int i2 = this.zze;
        try {
            int i3 = i2 + 1;
            try {
                this.zzc[i2] = b;
                this.zze = i3;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i2 = i3;
                throw new zzfa(i2, this.zzd, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    public final void zzc(byte[] bArr, int i2, int i3) throws IOException {
        try {
            System.arraycopy(bArr, i2, this.zzc, this.zze, i3);
            this.zze += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new zzfa(this.zze, this.zzd, i3, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzd(int i2, boolean z) throws IOException {
        zzu(i2 << 3);
        zzb(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zze(byte[] bArr, int i2, int i3) throws IOException {
        zzu(i3);
        zzc(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzf(int i2, zzev zzevVar) throws IOException {
        zzu((i2 << 3) | 2);
        zzg(zzevVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzg(zzev zzevVar) throws IOException {
        zzu(zzevVar.zze());
        zzevVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzh(int i2, int i3) throws IOException {
        zzu((i2 << 3) | 5);
        zzi(i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzi(int i2) throws IOException {
        int i3 = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i3] = (byte) i2;
            bArr[i3 + 1] = (byte) (i2 >> 8);
            bArr[i3 + 2] = (byte) (i2 >> 16);
            bArr[i3 + 3] = (byte) (i2 >> 24);
            this.zze = i3 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzfa(i3, this.zzd, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzj(int i2, long j) throws IOException {
        zzu((i2 << 3) | 1);
        zzk(j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzk(long j) throws IOException {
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
            throw new zzfa(i2, this.zzd, 8, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzl(int i2, int i3) throws IOException {
        zzu(i2 << 3);
        zzm(i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzm(int i2) throws IOException {
        if (i2 >= 0) {
            zzu(i2);
        } else {
            zzw(i2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzn(zzhb zzhbVar) throws IOException {
        zzu(zzhbVar.zzn());
        zzhbVar.zzD(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzo(int i2, zzhb zzhbVar) throws IOException {
        zzu(11);
        zzt(2, i2);
        zzu(26);
        zzn(zzhbVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzp(int i2, zzev zzevVar) throws IOException {
        zzu(11);
        zzt(2, i2);
        zzf(3, zzevVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzq(int i2, String str) throws IOException {
        zzu((i2 << 3) | 2);
        zzr(str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzr(String str) throws IOException {
        int i2 = this.zze;
        try {
            int iZzy = zzfc.zzy(str.length() * 3);
            int iZzy2 = zzfc.zzy(str.length());
            if (iZzy2 != iZzy) {
                zzu(zzin.zzb(str));
                byte[] bArr = this.zzc;
                int i3 = this.zze;
                this.zze = zzin.zza(str, bArr, i3, this.zzd - i3);
                return;
            }
            int i4 = i2 + iZzy2;
            this.zze = i4;
            int iZza = zzin.zza(str, this.zzc, i4, this.zzd - i4);
            this.zze = i2;
            zzu((iZza - i2) - iZzy2);
            this.zze = iZza;
        } catch (IndexOutOfBoundsException e) {
            throw new zzfa(e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzs(int i2, int i3) throws IOException {
        zzu((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzt(int i2, int i3) throws IOException {
        zzu(i2 << 3);
        zzu(i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzu(int i2) throws IOException {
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
                    throw new zzfa(i3, this.zzd, 1, e);
                }
            }
            throw new zzfa(i3, this.zzd, 1, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzv(int i2, long j) throws IOException {
        zzu(i2 << 3);
        zzw(j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfc
    public final void zzw(long j) throws IOException {
        byte[] bArr;
        int i2;
        byte[] bArr2;
        int i3 = this.zze;
        if (!zzfc.zzc || this.zzd - i3 < 10) {
            while (true) {
                long j2 = j & (-128);
                bArr = this.zzc;
                if (j2 == 0) {
                    break;
                }
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (((int) j) | 128);
                    j >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzfa(i2, this.zzd, 1, e);
                }
                throw new zzfa(i2, this.zzd, 1, e);
            }
            i2 = i3 + 1;
            bArr[i3] = (byte) j;
        } else {
            while (true) {
                long j3 = j & (-128);
                bArr2 = this.zzc;
                if (j3 == 0) {
                    break;
                }
                zzii.zzn(bArr2, i3, (byte) (((int) j) | 128));
                j >>>= 7;
                i3++;
            }
            i2 = i3 + 1;
            zzii.zzn(bArr2, i3, (byte) j);
        }
        this.zze = i2;
    }
}

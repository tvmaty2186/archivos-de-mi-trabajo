package com.google.android.gms.internal.consent_sdk;

import defpackage.j2b;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzpt extends zzpq {
    private final OutputStream zzg;

    public zzpt(OutputStream outputStream, int i2) {
        super(i2);
        if (outputStream != null) {
            this.zzg = outputStream;
        } else {
            j2b.o("out");
            throw null;
        }
    }

    private final void zzG() throws IOException {
        this.zzg.write(this.zza, 0, this.zzc);
        this.zzc = 0;
    }

    private final void zzH(int i2) throws IOException {
        if (this.zzb - this.zzc < i2) {
            zzG();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzI() throws IOException {
        if (this.zzc > 0) {
            zzG();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzJ(byte b) throws IOException {
        if (this.zzc == this.zzb) {
            zzG();
        }
        zzc(b);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzK(int i2, boolean z) throws IOException {
        zzH(11);
        zzf(i2 << 3);
        zzc(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzL(byte[] bArr, int i2, int i3) throws IOException {
        zzw(i3);
        zzz(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv, com.google.android.gms.internal.consent_sdk.zzpe
    public final void zza(byte[] bArr, int i2, int i3) throws IOException {
        zzz(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzh(int i2, zzpm zzpmVar) throws IOException {
        zzw((i2 << 3) | 2);
        zzi(zzpmVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzi(zzpm zzpmVar) throws IOException {
        zzw(zzpmVar.zzd());
        zzpmVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzj(int i2, int i3) throws IOException {
        zzH(14);
        zzf((i2 << 3) | 5);
        zzd(i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzk(int i2) throws IOException {
        zzH(4);
        zzd(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzl(int i2, long j) throws IOException {
        zzH(18);
        zzf((i2 << 3) | 1);
        zze(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzm(long j) throws IOException {
        zzH(8);
        zze(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzn(int i2, int i3) throws IOException {
        zzH(20);
        zzf(i2 << 3);
        if (i3 >= 0) {
            zzf(i3);
        } else {
            zzg(i3);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzo(int i2) throws IOException {
        if (i2 >= 0) {
            zzw(i2);
        } else {
            zzy(i2);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzp(zzrq zzrqVar) throws IOException {
        zzw(zzrqVar.zzn());
        zzrqVar.zzB(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzq(int i2, zzrq zzrqVar) throws IOException {
        zzw(11);
        zzv(2, i2);
        zzw(26);
        zzp(zzrqVar);
        zzw(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzr(int i2, zzpm zzpmVar) throws IOException {
        zzw(11);
        zzv(2, i2);
        zzh(3, zzpmVar);
        zzw(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzs(int i2, String str) throws IOException {
        zzw((i2 << 3) | 2);
        zzt(str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzt(String str) throws IOException {
        int iZzb;
        try {
            int length = str.length() * 3;
            int iZzC = zzpv.zzC(length);
            int i2 = iZzC + length;
            int i3 = this.zzb;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iZza = zzsy.zza(str, bArr, 0, length);
                zzw(iZza);
                zzz(bArr, 0, iZza);
                return;
            }
            if (i2 > i3 - this.zzc) {
                zzG();
            }
            int iZzC2 = zzpv.zzC(str.length());
            int i4 = this.zzc;
            try {
                if (iZzC2 == iZzC) {
                    int i5 = i4 + iZzC2;
                    this.zzc = i5;
                    int iZza2 = zzsy.zza(str, this.zza, i5, i3 - i5);
                    this.zzc = i4;
                    iZzb = (iZza2 - i4) - iZzC2;
                    zzf(iZzb);
                    this.zzc = iZza2;
                } else {
                    iZzb = zzsy.zzb(str);
                    zzf(iZzb);
                    this.zzc = zzsy.zza(str, this.zza, this.zzc, iZzb);
                }
                this.zzd += iZzb;
            } catch (zzsx e) {
                this.zzd -= this.zzc - i4;
                this.zzc = i4;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new zzps(e2);
            }
        } catch (zzsx e3) {
            zzE(str, e3);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzu(int i2, int i3) throws IOException {
        zzw((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzv(int i2, int i3) throws IOException {
        zzH(20);
        zzf(i2 << 3);
        zzf(i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzw(int i2) throws IOException {
        zzH(5);
        zzf(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzx(int i2, long j) throws IOException {
        zzH(20);
        zzf(i2 << 3);
        zzg(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzy(long j) throws IOException {
        zzH(10);
        zzg(j);
    }

    public final void zzz(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.zzb;
        int i5 = this.zzc;
        int i6 = i4 - i5;
        byte[] bArr2 = this.zza;
        if (i6 >= i3) {
            System.arraycopy(bArr, 0, bArr2, i5, i3);
            this.zzc += i3;
            this.zzd += i3;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i5, i6);
        this.zzc = i4;
        this.zzd += i6;
        zzG();
        int i7 = i3 - i6;
        if (i7 <= i4) {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.zzc = i7;
        } else {
            this.zzg.write(bArr, i6, i7);
        }
        this.zzd += i7;
    }
}

package com.google.android.gms.internal.consent_sdk;

import defpackage.jl5;
import defpackage.zg0;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzpr extends zzpv {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    public zzpr(byte[] bArr, int i2, int i3) {
        super(null);
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            Locale locale = Locale.US;
            zg0.p(jl5.e(length, i3, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.zza = bArr;
        this.zzc = 0;
        this.zzb = i3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzJ(byte b) throws IOException {
        int i2 = this.zzc;
        try {
            int i3 = i2 + 1;
            try {
                this.zza[i2] = b;
                this.zzc = i3;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i2 = i3;
                throw new zzps(i2, this.zzb, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzK(int i2, boolean z) throws IOException {
        zzw(i2 << 3);
        zzJ(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzL(byte[] bArr, int i2, int i3) throws IOException {
        zzw(i3);
        zze(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv, com.google.android.gms.internal.consent_sdk.zzpe
    public final void zza(byte[] bArr, int i2, int i3) throws IOException {
        zze(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    public final void zze(byte[] bArr, int i2, int i3) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.zza, this.zzc, i3);
            this.zzc += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(this.zzc, this.zzb, i3, e);
        }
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
        zzw((i2 << 3) | 5);
        zzk(i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzk(int i2) throws IOException {
        int i3 = this.zzc;
        try {
            byte[] bArr = this.zza;
            bArr[i3] = (byte) i2;
            bArr[i3 + 1] = (byte) (i2 >> 8);
            bArr[i3 + 2] = (byte) (i2 >> 16);
            bArr[i3 + 3] = (byte) (i2 >> 24);
            this.zzc = i3 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(i3, this.zzb, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzl(int i2, long j) throws IOException {
        zzw((i2 << 3) | 1);
        zzm(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzm(long j) throws IOException {
        int i2 = this.zzc;
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(i2, this.zzb, 8, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzn(int i2, int i3) throws IOException {
        zzw(i2 << 3);
        zzo(i3);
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
        int i2 = this.zzc;
        try {
            int iZzC = zzpv.zzC(str.length() * 3);
            int iZzC2 = zzpv.zzC(str.length());
            if (iZzC2 != iZzC) {
                zzw(zzsy.zzb(str));
                byte[] bArr = this.zza;
                int i3 = this.zzc;
                this.zzc = zzsy.zza(str, bArr, i3, this.zzb - i3);
                return;
            }
            int i4 = i2 + iZzC2;
            this.zzc = i4;
            int iZza = zzsy.zza(str, this.zza, i4, this.zzb - i4);
            this.zzc = i2;
            zzw((iZza - i2) - iZzC2);
            this.zzc = iZza;
        } catch (zzsx e) {
            this.zzc = i2;
            zzE(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzps(e2);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzu(int i2, int i3) throws IOException {
        zzw((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzv(int i2, int i3) throws IOException {
        zzw(i2 << 3);
        zzw(i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzw(int i2) throws IOException {
        int i3;
        int i4 = this.zzc;
        while (true) {
            int i5 = i2 & (-128);
            byte[] bArr = this.zza;
            if (i5 == 0) {
                i3 = i4 + 1;
                bArr[i4] = (byte) i2;
                this.zzc = i3;
                return;
            } else {
                i3 = i4 + 1;
                try {
                    bArr[i4] = (byte) (i2 | 128);
                    i2 >>>= 7;
                    i4 = i3;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzps(i3, this.zzb, 1, e);
                }
            }
            throw new zzps(i3, this.zzb, 1, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzx(int i2, long j) throws IOException {
        zzw(i2 << 3);
        zzy(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzy(long j) throws IOException {
        byte[] bArr;
        int i2;
        byte[] bArr2;
        int i3 = this.zzc;
        if (!zzpv.zzb || this.zzb - i3 < 10) {
            while (true) {
                long j2 = j & (-128);
                bArr = this.zza;
                if (j2 == 0) {
                    break;
                }
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (((int) j) | 128);
                    j >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzps(i2, this.zzb, 1, e);
                }
                throw new zzps(i2, this.zzb, 1, e);
            }
            i2 = i3 + 1;
            bArr[i3] = (byte) j;
        } else {
            while (true) {
                long j3 = j & (-128);
                bArr2 = this.zza;
                if (j3 == 0) {
                    break;
                }
                zzsw.zzn(bArr2, i3, (byte) (((int) j) | 128));
                j >>>= 7;
                i3++;
            }
            i2 = i3 + 1;
            zzsw.zzn(bArr2, i3, (byte) j);
        }
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void zzI() {
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhd {
    private byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private int zze = 0;

    public zzhd(byte[] bArr, int i2, int i3) {
        this.zza = bArr;
        this.zzc = i2;
        this.zzd = i2;
        this.zzb = i3;
        zzk();
    }

    private final int zzi() {
        int i2 = 0;
        while (!zze()) {
            i2++;
        }
        return ((1 << i2) - 1) + (i2 > 0 ? zzf(i2) : 0);
    }

    private final boolean zzj(int i2) {
        int i3 = i2 - 2;
        if (this.zzc > i3 || i2 >= this.zzb) {
            return false;
        }
        byte[] bArr = this.zza;
        return bArr[i2] == 3 && bArr[i3] == 0 && bArr[i2 + (-1)] == 0;
    }

    private final void zzk() {
        int i2;
        int i3 = this.zzd;
        boolean z = false;
        if (i3 >= 0 && (i3 < (i2 = this.zzb) || (i3 == i2 && this.zze == 0))) {
            z = true;
        }
        zzgvz.zzh(z);
    }

    public final void zza() {
        int i2 = this.zze + 1;
        this.zze = i2;
        if (i2 == 8) {
            this.zze = 0;
            int i3 = this.zzd;
            this.zzd = i3 + (true == zzj(i3 + 1) ? 2 : 1);
        }
        zzk();
    }

    public final void zzb(int i2) {
        int i3 = this.zzd;
        int i4 = i2 / 8;
        int i5 = i3 + i4;
        this.zzd = i5;
        int i6 = (i2 - (i4 * 8)) + this.zze;
        this.zze = i6;
        if (i6 > 7) {
            this.zzd = i5 + 1;
            this.zze = i6 - 8;
        }
        while (true) {
            i3++;
            if (i3 > this.zzd) {
                zzk();
                return;
            } else if (zzj(i3)) {
                this.zzd++;
                i3 += 2;
            }
        }
    }

    public final void zzc() {
        int i2 = this.zze;
        if (i2 > 0) {
            zzb(8 - i2);
        }
    }

    public final boolean zzd(int i2) {
        int i3 = this.zzd;
        int i4 = i2 / 8;
        int i5 = i3 + i4;
        int i6 = (this.zze + i2) - (i4 * 8);
        if (i6 > 7) {
            i5++;
            i6 -= 8;
        }
        while (true) {
            i3++;
            if (i3 > i5 || i5 > this.zzb) {
                break;
            }
            if (zzj(i3)) {
                i5++;
                i3 += 2;
            }
        }
        int i7 = this.zzb;
        if (i5 >= i7) {
            return i5 == i7 && i6 == 0;
        }
        return true;
    }

    public final boolean zze() {
        int i2 = this.zza[this.zzd] & (128 >> this.zze);
        zza();
        return i2 != 0;
    }

    public final int zzf(int i2) {
        int i3;
        this.zze += i2;
        int i4 = 0;
        while (true) {
            i3 = this.zze;
            int i5 = 2;
            if (i3 <= 8) {
                break;
            }
            int i6 = i3 - 8;
            this.zze = i6;
            byte[] bArr = this.zza;
            int i7 = this.zzd;
            i4 |= (bArr[i7] & 255) << i6;
            if (true != zzj(i7 + 1)) {
                i5 = 1;
            }
            this.zzd = i7 + i5;
        }
        byte[] bArr2 = this.zza;
        int i8 = this.zzd;
        int i9 = i4 | ((bArr2[i8] & 255) >> (8 - i3));
        int i10 = 32 - i2;
        if (i3 == 8) {
            this.zze = 0;
            this.zzd = i8 + (true != zzj(i8 + 1) ? 1 : 2);
        }
        int i11 = ((-1) >>> i10) & i9;
        zzk();
        return i11;
    }

    public final int zzg() {
        return zzi();
    }

    public final int zzh() {
        int iZzi = zzi();
        int i2 = iZzi % 2;
        return ((iZzi + 1) / 2) * (i2 == 0 ? -1 : 1);
    }
}

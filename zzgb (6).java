package com.google.android.gms.internal.fido;

import defpackage.dv9;
import defpackage.j2b;
import defpackage.l2c;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgb {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean zzh;

    private zzgb(String str, char[] cArr, byte[] bArr, boolean z) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int iZzb = zzgh.zzb(length, RoundingMode.UNNECESSARY);
            this.zzb = iZzb;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iZzb);
            int i2 = 1 << (3 - iNumberOfTrailingZeros);
            this.zzc = i2;
            this.zzd = iZzb >> iNumberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i2];
            for (int i3 = 0; i3 < this.zzd; i3++) {
                zArr[zzgh.zza(i3 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = z;
        } catch (ArithmeticException e) {
            l2c.l(dv9.h("Illegal alphabet length ", cArr.length), e);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgb) {
            zzgb zzgbVar = (zzgb) obj;
            if (this.zzh == zzgbVar.zzh && Arrays.equals(this.zzf, zzgbVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + (true != this.zzh ? 1237 : 1231);
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i2) {
        return this.zzf[i2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final zzgb zzb() {
        int i2;
        boolean z;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            char[] cArr = this.zzf;
            if (i4 >= cArr.length) {
                return this;
            }
            if (zzba.zza(cArr[i4])) {
                int i5 = 0;
                while (true) {
                    i2 = 65;
                    if (i5 >= cArr.length) {
                        z = false;
                        break;
                    }
                    char c = cArr[i5];
                    if (c >= 'A' && c <= 'Z') {
                        z = true;
                        break;
                    }
                    i5++;
                }
                zzbm.zzf(!z, "Cannot call upperCase() on a mixed-case alphabet");
                char[] cArr2 = new char[this.zzf.length];
                while (true) {
                    char[] cArr3 = this.zzf;
                    if (i3 >= cArr3.length) {
                        break;
                    }
                    char c2 = cArr3[i3];
                    if (zzba.zza(c2)) {
                        c2 ^= 32;
                    }
                    cArr2[i3] = (char) c2;
                    i3++;
                }
                zzgb zzgbVar = new zzgb(this.zze.concat(".upperCase()"), cArr2);
                if (!this.zzh || zzgbVar.zzh) {
                    return zzgbVar;
                }
                byte[] bArr = zzgbVar.zzg;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                while (true) {
                    if (i2 > 90) {
                        return new zzgb(zzgbVar.zze.concat(".ignoreCase()"), zzgbVar.zzf, bArrCopyOf, true);
                    }
                    int i6 = i2 | 32;
                    byte[] bArr2 = zzgbVar.zzg;
                    byte b = bArr2[i2];
                    byte b2 = bArr2[i6];
                    if (b == -1) {
                        bArrCopyOf[i2] = b2;
                    } else {
                        char c3 = (char) i2;
                        char c4 = (char) i6;
                        if (b2 != -1) {
                            j2b.h(zzbo.zza("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c3), Character.valueOf(c4)));
                            return null;
                        }
                        bArrCopyOf[i6] = b;
                    }
                    i2++;
                }
            } else {
                i4++;
            }
        }
    }

    public final boolean zzc(char c) {
        byte[] bArr = this.zzg;
        return bArr.length > 61 && bArr[61] != -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzgb(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i2 = 0; i2 < cArr.length; i2++) {
            char c = cArr[i2];
            boolean z = true;
            zzbm.zzd(c < 128, "Non-ASCII character: %s", c);
            if (bArr[c] != -1) {
                z = false;
            }
            zzbm.zzd(z, "Duplicate character: %s", c);
            bArr[c] = (byte) i2;
        }
        this(str, cArr, bArr, false);
    }
}

package com.google.ads.interactivemedia.v3.internal;

import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.l2c;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzsc {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean[] zzh;
    private final boolean zzi;

    private zzsc(String str, char[] cArr, byte[] bArr, boolean z) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int iZza = zzsl.zza(length, RoundingMode.UNNECESSARY);
            this.zzb = iZza;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iZza);
            int i2 = 1 << (3 - iNumberOfTrailingZeros);
            this.zzc = i2;
            this.zzd = iZza >> iNumberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i2];
            for (int i3 = 0; i3 < this.zzd; i3++) {
                zArr[zzsl.zzb(i3 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = zArr;
            this.zzi = z;
        } catch (ArithmeticException e) {
            int length2 = cArr.length;
            l2c.l(jl5.j(new StringBuilder(String.valueOf(length2).length() + 24), "Illegal alphabet length ", length2), e);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzsc) {
            zzsc zzscVar = (zzsc) obj;
            if (this.zzi == zzscVar.zzi && Arrays.equals(this.zzf, zzscVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + (true != this.zzi ? 1237 : 1231);
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i2) {
        return this.zzf[i2];
    }

    public final boolean zzb(int i2) {
        return this.zzh[i2 % this.zzc];
    }

    public final int zzc(char c) throws zzsf {
        if (c > 127) {
            throw new zzsf("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        byte b = this.zzg[c];
        if (b != -1) {
            return b;
        }
        if (c <= ' ' || c == 127) {
            throw new zzsf("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        throw new zzsf(ij6.i(c, "Unrecognized character: ", new StringBuilder(String.valueOf(c).length() + 24)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    public final zzsc zzd() {
        boolean z;
        int i2 = 0;
        while (true) {
            char[] cArr = this.zzf;
            int length = cArr.length;
            if (i2 >= length) {
                return this;
            }
            if (zzpe.zza(cArr[i2])) {
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z = false;
                        break;
                    }
                    char c = cArr[i3];
                    if (c >= 'a' && c <= 'z') {
                        z = true;
                        break;
                    }
                    i3++;
                }
                zzpn.zze(!z, "Cannot call lowerCase() on a mixed-case alphabet");
                char[] cArr2 = new char[cArr.length];
                for (int i4 = 0; i4 < cArr.length; i4++) {
                    char c2 = cArr[i4];
                    if (zzpe.zza(c2)) {
                        c2 ^= 32;
                    }
                    cArr2[i4] = (char) c2;
                }
                zzsc zzscVar = new zzsc(this.zze.concat(".lowerCase()"), cArr2);
                if (!this.zzi || zzscVar.zzi) {
                    return zzscVar;
                }
                byte[] bArr = zzscVar.zzg;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                int i5 = 65;
                while (true) {
                    if (i5 > 90) {
                        return new zzsc(zzscVar.zze.concat(".ignoreCase()"), zzscVar.zzf, bArrCopyOf, true);
                    }
                    int i6 = i5 | 32;
                    byte b = bArr[i5];
                    byte b2 = bArr[i6];
                    if (b == -1) {
                        bArrCopyOf[i5] = b2;
                    } else {
                        char c3 = (char) i5;
                        char c4 = (char) i6;
                        if (b2 != -1) {
                            j2b.h(zzps.zzc("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c3), Character.valueOf(c4)));
                            return null;
                        }
                        bArrCopyOf[i6] = b;
                    }
                    i5++;
                }
            } else {
                i2++;
            }
        }
    }

    public final boolean zze(char c) {
        byte[] bArr = this.zzg;
        return bArr.length > 61 && bArr[61] != -1;
    }

    public final /* synthetic */ char[] zzf() {
        return this.zzf;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzsc(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i2 = 0; i2 < cArr.length; i2++) {
            char c = cArr[i2];
            boolean z = true;
            zzpn.zzc(c < 128, "Non-ASCII character: %s", c);
            if (bArr[c] != -1) {
                z = false;
            }
            zzpn.zzc(z, "Duplicate character: %s", c);
            bArr[c] = (byte) i2;
        }
        this(str, cArr, bArr, false);
    }
}

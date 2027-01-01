package com.google.ads.interactivemedia.v3.internal;

import defpackage.jl5;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class zzsg extends zzsh {
    private volatile zzsh zza;
    final zzsc zzb;
    final Character zzc;

    public zzsg(zzsc zzscVar, Character ch) {
        this.zzb = zzscVar;
        boolean z = true;
        if (ch != null && zzscVar.zze('=')) {
            z = false;
        }
        zzpn.zzd(z, "Padding character %s was already in alphabet", ch);
        this.zzc = ch;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzsg) {
            zzsg zzsgVar = (zzsg) obj;
            if (this.zzb.equals(zzsgVar.zzb) && Objects.equals(this.zzc, zzsgVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode() ^ Objects.hashCode(this.zzc);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        zzsc zzscVar = this.zzb;
        sb.append(zzscVar);
        if (8 % zzscVar.zzb != 0) {
            Character ch = this.zzc;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsh
    public void zza(Appendable appendable, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        zzpn.zzi(0, i3, bArr.length);
        while (i4 < i3) {
            int i5 = this.zzb.zzd;
            zze(appendable, bArr, i4, Math.min(i5, i3 - i4));
            i4 += i5;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsh
    public int zzb(byte[] bArr, CharSequence charSequence) throws zzsf {
        int i2;
        CharSequence charSequenceZzg = zzg(charSequence);
        int length = charSequenceZzg.length();
        zzsc zzscVar = this.zzb;
        if (!zzscVar.zzb(length)) {
            int length2 = charSequenceZzg.length();
            throw new zzsf(jl5.j(new StringBuilder(String.valueOf(length2).length() + 21), "Invalid input length ", length2));
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < charSequenceZzg.length()) {
            long jZzc = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                i2 = zzscVar.zzc;
                if (i5 >= i2) {
                    break;
                }
                jZzc <<= zzscVar.zzb;
                if (i3 + i5 < charSequenceZzg.length()) {
                    jZzc |= (long) zzscVar.zzc(charSequenceZzg.charAt(i6 + i3));
                    i6++;
                }
                i5++;
            }
            int i7 = zzscVar.zzd;
            int i8 = i6 * zzscVar.zzb;
            int i9 = (i7 - 1) * 8;
            while (i9 >= (i7 * 8) - i8) {
                bArr[i4] = (byte) ((jZzc >>> i9) & 255);
                i9 -= 8;
                i4++;
            }
            i3 += i2;
        }
        return i4;
    }

    public zzsh zzc(zzsc zzscVar, Character ch) {
        return new zzsg(zzscVar, ch);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsh
    public final int zzd(int i2) {
        zzsc zzscVar = this.zzb;
        return zzscVar.zzc * zzsl.zzb(i2, zzscVar.zzd, RoundingMode.CEILING);
    }

    public final void zze(Appendable appendable, byte[] bArr, int i2, int i3) throws IOException {
        zzpn.zzi(i2, i2 + i3, bArr.length);
        zzsc zzscVar = this.zzb;
        int i4 = zzscVar.zzd;
        int i5 = 0;
        zzpn.zza(i3 <= i4);
        long j = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            j = (j | ((long) (bArr[i2 + i6] & 255))) << 8;
        }
        int i7 = (i3 + 1) * 8;
        int i8 = zzscVar.zzb;
        while (i5 < i3 * 8) {
            appendable.append(zzscVar.zza(zzscVar.zza & ((int) (j >>> ((i7 - i8) - i5)))));
            i5 += i8;
        }
        if (this.zzc != null) {
            while (i5 < i4 * 8) {
                appendable.append('=');
                i5 += i8;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsh
    public final int zzf(int i2) {
        return (int) (((((long) this.zzb.zzb) * ((long) i2)) + 7) / 8);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsh
    public final CharSequence zzg(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzc == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsh
    public final zzsh zzh() {
        zzsh zzshVarZzc = this.zza;
        if (zzshVarZzc == null) {
            zzsc zzscVar = this.zzb;
            zzsc zzscVarZzd = zzscVar.zzd();
            zzshVarZzc = zzscVarZzd == zzscVar ? this : zzc(zzscVarZzd, this.zzc);
            this.zza = zzshVarZzc;
        }
        return zzshVarZzc;
    }

    public zzsg(String str, String str2, Character ch) {
        this(new zzsc(str, str2.toCharArray()), ch);
    }
}

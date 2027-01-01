package com.google.android.gms.internal.ads;

import defpackage.jl5;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class zzhbv extends zzhbw {
    private volatile zzhbw zza;
    final zzhbr zzb;
    final Character zzc;

    public zzhbv(zzhbr zzhbrVar, Character ch) {
        this.zzb = zzhbrVar;
        boolean z = true;
        if (ch != null && zzhbrVar.zze('=')) {
            z = false;
        }
        zzgvz.zzf(z, "Padding character %s was already in alphabet", ch);
        this.zzc = ch;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzhbv) {
            zzhbv zzhbvVar = (zzhbv) obj;
            if (this.zzb.equals(zzhbvVar.zzb) && Objects.equals(this.zzc, zzhbvVar.zzc)) {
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
        zzhbr zzhbrVar = this.zzb;
        sb.append(zzhbrVar);
        if (8 % zzhbrVar.zzb != 0) {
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

    @Override // com.google.android.gms.internal.ads.zzhbw
    public void zza(Appendable appendable, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        zzgvz.zzn(0, i3, bArr.length);
        while (i4 < i3) {
            int i5 = this.zzb.zzd;
            zze(appendable, bArr, i4, Math.min(i5, i3 - i4));
            i4 += i5;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public int zzb(byte[] bArr, CharSequence charSequence) throws zzhbu {
        int i2;
        CharSequence charSequenceZzg = zzg(charSequence);
        int length = charSequenceZzg.length();
        zzhbr zzhbrVar = this.zzb;
        if (!zzhbrVar.zzb(length)) {
            int length2 = charSequenceZzg.length();
            throw new zzhbu(jl5.j(new StringBuilder(String.valueOf(length2).length() + 21), "Invalid input length ", length2));
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < charSequenceZzg.length()) {
            long jZzc = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                i2 = zzhbrVar.zzc;
                if (i5 >= i2) {
                    break;
                }
                jZzc <<= zzhbrVar.zzb;
                if (i3 + i5 < charSequenceZzg.length()) {
                    jZzc |= (long) zzhbrVar.zzc(charSequenceZzg.charAt(i6 + i3));
                    i6++;
                }
                i5++;
            }
            int i7 = zzhbrVar.zzd;
            int i8 = i6 * zzhbrVar.zzb;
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

    public zzhbw zzc(zzhbr zzhbrVar, Character ch) {
        return new zzhbv(zzhbrVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final int zzd(int i2) {
        zzhbr zzhbrVar = this.zzb;
        return zzhbrVar.zzc * zzhcj.zzb(i2, zzhbrVar.zzd, RoundingMode.CEILING);
    }

    public final void zze(Appendable appendable, byte[] bArr, int i2, int i3) throws IOException {
        zzgvz.zzn(i2, i2 + i3, bArr.length);
        zzhbr zzhbrVar = this.zzb;
        int i4 = zzhbrVar.zzd;
        int i5 = 0;
        zzgvz.zza(i3 <= i4);
        long j = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            j = (j | ((long) (bArr[i2 + i6] & 255))) << 8;
        }
        int i7 = (i3 + 1) * 8;
        int i8 = zzhbrVar.zzb;
        while (i5 < i3 * 8) {
            appendable.append(zzhbrVar.zza(zzhbrVar.zza & ((int) (j >>> ((i7 - i8) - i5)))));
            i5 += i8;
        }
        if (this.zzc != null) {
            while (i5 < i4 * 8) {
                appendable.append('=');
                i5 += i8;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final int zzf(int i2) {
        return (int) (((((long) this.zzb.zzb) * ((long) i2)) + 7) / 8);
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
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

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final zzhbw zzh() {
        return this.zzc == null ? this : zzc(this.zzb, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final zzhbw zzi() {
        zzhbw zzhbwVarZzc = this.zza;
        if (zzhbwVarZzc == null) {
            zzhbr zzhbrVar = this.zzb;
            zzhbr zzhbrVarZzd = zzhbrVar.zzd();
            zzhbwVarZzc = zzhbrVarZzd == zzhbrVar ? this : zzc(zzhbrVarZzd, this.zzc);
            this.zza = zzhbwVarZzc;
        }
        return zzhbwVarZzc;
    }

    public zzhbv(String str, String str2, Character ch) {
        this(new zzhbr(str, str2.toCharArray()), ch);
    }
}

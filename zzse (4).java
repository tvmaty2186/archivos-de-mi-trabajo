package com.google.ads.interactivemedia.v3.internal;

import defpackage.jl5;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzse extends zzsg {
    private zzse(zzsc zzscVar, Character ch) {
        super(zzscVar, ch);
        zzpn.zza(zzscVar.zzf().length == 64);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsg, com.google.ads.interactivemedia.v3.internal.zzsh
    public final void zza(Appendable appendable, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        zzpn.zzi(0, i3, bArr.length);
        for (int i5 = i3; i5 >= 3; i5 -= 3) {
            int i6 = bArr[i4] & 255;
            int i7 = bArr[i4 + 1] & 255;
            int i8 = bArr[i4 + 2] & 255;
            zzsc zzscVar = this.zzb;
            int i9 = (i7 << 8) | (i6 << 16) | i8;
            appendable.append(zzscVar.zza(i9 >>> 18));
            appendable.append(zzscVar.zza((i9 >>> 12) & 63));
            appendable.append(zzscVar.zza((i9 >>> 6) & 63));
            appendable.append(zzscVar.zza(i9 & 63));
            i4 += 3;
        }
        if (i4 < i3) {
            zze(appendable, bArr, i4, i3 - i4);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsg, com.google.ads.interactivemedia.v3.internal.zzsh
    public final int zzb(byte[] bArr, CharSequence charSequence) throws zzsf {
        CharSequence charSequenceZzg = zzg(charSequence);
        int length = charSequenceZzg.length();
        zzsc zzscVar = this.zzb;
        if (!zzscVar.zzb(length)) {
            int length2 = charSequenceZzg.length();
            throw new zzsf(jl5.j(new StringBuilder(String.valueOf(length2).length() + 21), "Invalid input length ", length2));
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < charSequenceZzg.length()) {
            int i4 = i3 + 1;
            int iZzc = (zzscVar.zzc(charSequenceZzg.charAt(i2 + 1)) << 12) | (zzscVar.zzc(charSequenceZzg.charAt(i2)) << 18);
            bArr[i3] = (byte) (iZzc >>> 16);
            int i5 = i2 + 2;
            if (i5 < charSequenceZzg.length()) {
                int i6 = i2 + 3;
                int iZzc2 = iZzc | (zzscVar.zzc(charSequenceZzg.charAt(i5)) << 6);
                int i7 = i3 + 2;
                bArr[i4] = (byte) ((iZzc2 >>> 8) & 255);
                if (i6 < charSequenceZzg.length()) {
                    i2 += 4;
                    i3 += 3;
                    bArr[i7] = (byte) ((iZzc2 | zzscVar.zzc(charSequenceZzg.charAt(i6))) & 255);
                } else {
                    i3 = i7;
                    i2 = i6;
                }
            } else {
                i2 = i5;
                i3 = i4;
            }
        }
        return i3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsg
    public final zzsh zzc(zzsc zzscVar, Character ch) {
        return new zzse(zzscVar, ch);
    }

    public zzse(String str, String str2, Character ch) {
        this(new zzsc(str, str2.toCharArray()), ch);
    }
}

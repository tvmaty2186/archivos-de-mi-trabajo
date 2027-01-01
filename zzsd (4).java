package com.google.ads.interactivemedia.v3.internal;

import defpackage.jl5;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzsd extends zzsg {
    final char[] zza;

    private zzsd(zzsc zzscVar) {
        super(zzscVar, null);
        this.zza = new char[512];
        zzpn.zza(zzscVar.zzf().length == 16);
        for (int i2 = 0; i2 < 256; i2++) {
            this.zza[i2] = zzscVar.zza(i2 >>> 4);
            this.zza[i2 | 256] = zzscVar.zza(i2 & 15);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsg, com.google.ads.interactivemedia.v3.internal.zzsh
    public final void zza(Appendable appendable, byte[] bArr, int i2, int i3) throws IOException {
        zzpn.zzi(0, i3, bArr.length);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = bArr[i4] & 255;
            char[] cArr = this.zza;
            appendable.append(cArr[i5]);
            appendable.append(cArr[i5 | 256]);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsg, com.google.ads.interactivemedia.v3.internal.zzsh
    public final int zzb(byte[] bArr, CharSequence charSequence) throws zzsf {
        if (charSequence.length() % 2 == 1) {
            int length = charSequence.length();
            throw new zzsf(jl5.j(new StringBuilder(String.valueOf(length).length() + 21), "Invalid input length ", length));
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < charSequence.length()) {
            zzsc zzscVar = this.zzb;
            bArr[i3] = (byte) (zzscVar.zzc(charSequence.charAt(i2 + 1)) | (zzscVar.zzc(charSequence.charAt(i2)) << 4));
            i2 += 2;
            i3++;
        }
        return i3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsg
    public final zzsh zzc(zzsc zzscVar, Character ch) {
        return new zzsd(zzscVar);
    }

    public zzsd(String str, String str2) {
        this(new zzsc("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }
}

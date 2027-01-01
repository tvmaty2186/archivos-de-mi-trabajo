package com.google.android.gms.internal.ads;

import defpackage.k5c;
import defpackage.v10;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzawn {
    public static final zzawn zzb = new zzawn(new byte[0]);
    public static final Comparator zzc = new zzawm();
    public final byte[] zza;

    public zzawn(byte[] bArr) {
        this.zza = bArr;
    }

    public static zzawn zze(byte[] bArr) {
        return new zzawn(zzh(bArr, 0, bArr.length));
    }

    public static zzawn zzf(String str) {
        return zze(str.getBytes(Charset.forName(zzawl.zza("Hn2H4l0="))));
    }

    public static int zzg(byte b) {
        int[] iArr = {2107654819, 15074090, 1957914693, -2142502098, -1902504939, -100121615, 100669, 1835342733, 837626799};
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        return b & ((iArr[7] % 837626799) ^ k5c.B((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, i8));
    }

    public static byte[] zzh(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzawn) {
            return Arrays.equals(this.zza, ((zzawn) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(Arrays.hashCode(this.zza));
    }

    public final String toString() {
        int[] iArr = {936621968, 262671172, 1099388327, 506341952, 1363551406, -1491858486, 110389885, 989492335, 981766422};
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int iB = k5c.B((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, i8);
        String string = Arrays.toString(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + ((i9 % 981766422) ^ iB));
        sb.append(zzawl.zza("CVC1qiQNJHikW0iU1TIPZA=="));
        sb.append(string);
        sb.append(zzawl.zza("Ng=="));
        return sb.toString();
    }

    public final byte[] zza() {
        byte[] bArr = this.zza;
        int length = bArr.length;
        return length == 0 ? new byte[0] : zzh(bArr, 0, length);
    }

    public final byte zzb(int i2) {
        int i3 = ((((~2106914653) & 587408197) | 1537377410) + ((2106914653 & 536945509) | 443419704)) - 2137956065;
        int i4 = 2013725218 % 1633938701;
        int i5 = ((((~1287859999) & 62941354) | 437464817) + ((1287859999 & 1639989262) | 1644309956)) - 2060977796;
        int i6 = 1442767057 % 63299708;
        byte[] bArr = this.zza;
        int length = bArr.length;
        if (((length - (i2 + 1)) | i2) >= 0) {
            return bArr[i2];
        }
        if (i2 < 0) {
            StringBuilder sb = new StringBuilder(v10.a(i2, i3 ^ i4));
            sb.append(zzawl.zza("Akelqh1fajntGgo="));
            sb.append(i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(v10.a(length, v10.a(i2, i5 ^ i6)));
        String strZza = zzawl.zza("Akelqh1faDmxRUSK1T9GeQ==");
        String strZza2 = zzawl.zza("Zwk=");
        sb2.append(strZza);
        sb2.append(i2);
        sb2.append(strZza2);
        sb2.append(length);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    public final String zzc() {
        Charset charsetForName = Charset.forName(zzawl.zza("Hn2H4l0="));
        byte[] bArr = this.zza;
        return new String(bArr, 0, bArr.length, charsetForName);
    }

    public final zzawn zzd(zzawn zzawnVar) {
        byte[] bArr = zzawnVar.zza;
        int length = bArr.length;
        byte[] bArr2 = this.zza;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2 + length];
        System.arraycopy(bArr2, 0, bArr3, 0, length2);
        System.arraycopy(bArr, 0, bArr3, length2, length);
        return zze(bArr3);
    }
}

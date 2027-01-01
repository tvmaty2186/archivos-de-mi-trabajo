package com.google.android.gms.internal.ads;

import defpackage.x7c;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzifm {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i2, zzifl zziflVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return zzb(b, bArr, i3, zziflVar);
        }
        zziflVar.zza = b;
        return i3;
    }

    public static int zzb(int i2, byte[] bArr, int i3, zzifl zziflVar) {
        byte b = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b >= 0) {
            zziflVar.zza = i5 | (b << 7);
            return i4;
        }
        int i6 = i5 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zziflVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zziflVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zziflVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zziflVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zzc(byte[] bArr, int i2, int i3, zzifl zziflVar) throws zzihu {
        int iZza = zza(bArr, i2, zziflVar);
        int i4 = zziflVar.zza;
        if (i4 < 0) {
            x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i4 <= i3 - iZza) {
            return iZza;
        }
        x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int zzd(byte[] bArr, int i2, zzifl zziflVar) {
        long j = bArr[i2];
        int i3 = i2 + 1;
        if (j >= 0) {
            zziflVar.zzb = j;
            return i3;
        }
        int i4 = i2 + 2;
        byte b = bArr[i3];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i5 = 7;
        while (b < 0) {
            int i6 = i4 + 1;
            byte b2 = bArr[i4];
            i5 += 7;
            j2 |= ((long) (b2 & 127)) << i5;
            b = b2;
            i4 = i6;
        }
        zziflVar.zzb = j2;
        return i4;
    }

    public static int zze(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    public static long zzf(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public static int zzg(byte[] bArr, int i2, zzifl zziflVar) throws zzihu {
        int iZzc = zzc(bArr, i2, bArr.length, zziflVar);
        int i3 = zziflVar.zza;
        if (i3 == 0) {
            zziflVar.zzc = "";
            return iZzc;
        }
        zziflVar.zzc = zzijw.zze(bArr, iZzc, i3);
        return iZzc + i3;
    }

    public static int zzh(byte[] bArr, int i2, zzifl zziflVar) throws zzihu {
        int iZzc = zzc(bArr, i2, bArr.length, zziflVar);
        int i3 = zziflVar.zza;
        if (i3 == 0) {
            zziflVar.zzc = zzifx.zza;
            return iZzc;
        }
        zziflVar.zzc = zzifx.zzt(bArr, iZzc, i3);
        return iZzc + i3;
    }

    public static int zzi(zziiz zziizVar, byte[] bArr, int i2, int i3, zzifl zziflVar) throws IOException {
        Object objZza = zziizVar.zza();
        int iZzk = zzk(objZza, zziizVar, bArr, i2, i3, zziflVar);
        zziizVar.zzk(objZza);
        zziflVar.zzc = objZza;
        return iZzk;
    }

    public static int zzj(zziiz zziizVar, byte[] bArr, int i2, int i3, int i4, zzifl zziflVar) throws IOException {
        Object objZza = zziizVar.zza();
        int iZzl = zzl(objZza, zziizVar, bArr, i2, i3, i4, zziflVar);
        zziizVar.zzk(objZza);
        zziflVar.zzc = objZza;
        return iZzl;
    }

    public static int zzk(Object obj, zziiz zziizVar, byte[] bArr, int i2, int i3, zzifl zziflVar) throws IOException {
        int iZzc = zzc(bArr, i2, i3, zziflVar);
        int i4 = zziflVar.zza;
        int i5 = zziflVar.zze + 1;
        zziflVar.zze = i5;
        zzr(i5);
        int i6 = i4 + iZzc;
        zziizVar.zzj(obj, bArr, iZzc, i6, zziflVar);
        zziflVar.zze--;
        zziflVar.zzc = obj;
        return i6;
    }

    public static int zzl(Object obj, zziiz zziizVar, byte[] bArr, int i2, int i3, int i4, zzifl zziflVar) throws IOException {
        int i5 = zziflVar.zze + 1;
        zziflVar.zze = i5;
        zzr(i5);
        int iZzi = ((zziil) zziizVar).zzi(obj, bArr, i2, i3, i4, zziflVar);
        zziflVar.zze--;
        zziflVar.zzc = obj;
        return iZzi;
    }

    public static int zzm(int i2, byte[] bArr, int i3, int i4, zziho zzihoVar, zzifl zziflVar) {
        zzihd zzihdVar = (zzihd) zzihoVar;
        int iZza = zza(bArr, i3, zziflVar);
        zzihdVar.zzi(zziflVar.zza);
        while (iZza < i4) {
            int iZza2 = zza(bArr, iZza, zziflVar);
            if (i2 != zziflVar.zza) {
                break;
            }
            iZza = zza(bArr, iZza2, zziflVar);
            zzihdVar.zzi(zziflVar.zza);
        }
        return iZza;
    }

    public static int zzn(byte[] bArr, int i2, zziho zzihoVar, zzifl zziflVar) throws IOException {
        zzihd zzihdVar = (zzihd) zzihoVar;
        int iZzc = zzc(bArr, i2, bArr.length, zziflVar);
        int i3 = zziflVar.zza + iZzc;
        while (iZzc < i3) {
            iZzc = zza(bArr, iZzc, zziflVar);
            zzihdVar.zzi(zziflVar.zza);
        }
        if (iZzc == i3) {
            return iZzc;
        }
        x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int zzo(zziiz zziizVar, int i2, byte[] bArr, int i3, int i4, zziho zzihoVar, zzifl zziflVar) throws IOException {
        int iZzi = zzi(zziizVar, bArr, i3, i4, zziflVar);
        zzihoVar.add(zziflVar.zzc);
        while (iZzi < i4) {
            int iZza = zza(bArr, iZzi, zziflVar);
            if (i2 != zziflVar.zza) {
                break;
            }
            iZzi = zzi(zziizVar, bArr, iZza, i4, zziflVar);
            zzihoVar.add(zziflVar.zzc);
        }
        return iZzi;
    }

    public static int zzp(int i2, byte[] bArr, int i3, int i4, zzijl zzijlVar, zzifl zziflVar) throws zzihu {
        if ((i2 >>> 3) == 0) {
            x7c.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzd = zzd(bArr, i3, zziflVar);
            zzijlVar.zzk(i2, Long.valueOf(zziflVar.zzb));
            return iZzd;
        }
        if (i5 == 1) {
            zzijlVar.zzk(i2, Long.valueOf(zzf(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzc = zzc(bArr, i3, bArr.length, zziflVar);
            int i6 = zziflVar.zza;
            if (i6 == 0) {
                zzijlVar.zzk(i2, zzifx.zza);
            } else {
                zzijlVar.zzk(i2, zzifx.zzt(bArr, iZzc, i6));
            }
            return iZzc + i6;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                zzijlVar.zzk(i2, Integer.valueOf(zze(bArr, i3)));
                return i3 + 4;
            }
            x7c.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i2 & (-8)) | 4;
        zzijl zzijlVarZzb = zzijl.zzb();
        int i8 = zziflVar.zze + 1;
        zziflVar.zze = i8;
        zzr(i8);
        int i9 = 0;
        while (i3 < i4) {
            int iZza = zza(bArr, i3, zziflVar);
            int i10 = zziflVar.zza;
            if (i10 == i7) {
                i9 = i10;
                i3 = iZza;
                break;
            }
            i3 = zzp(i10, bArr, iZza, i4, zzijlVarZzb, zziflVar);
            i9 = i10;
        }
        zziflVar.zze--;
        if (i3 > i4 || i9 != i7) {
            x7c.v("Failed to parse the message.");
            return 0;
        }
        zzijlVar.zzk(i2, zzijlVarZzb);
        return i3;
    }

    public static int zzq(int i2, byte[] bArr, int i3, int i4, zzifl zziflVar) throws zzihu {
        if ((i2 >>> 3) == 0) {
            x7c.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return zzd(bArr, i3, zziflVar);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return zzc(bArr, i3, bArr.length, zziflVar) + zziflVar.zza;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            x7c.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = zziflVar.zze + 1;
        zziflVar.zze = i7;
        zzr(i7);
        int i8 = 0;
        while (i3 < i4) {
            i3 = zza(bArr, i3, zziflVar);
            i8 = zziflVar.zza;
            if (i8 == i6) {
                break;
            }
            i3 = zzq(i8, bArr, i3, i4, zziflVar);
        }
        zziflVar.zze--;
        if (i3 <= i4 && i8 == i6) {
            return i3;
        }
        x7c.v("Failed to parse the message.");
        return 0;
    }

    private static void zzr(int i2) throws zzihu {
        if (i2 < zzb) {
            return;
        }
        x7c.v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}

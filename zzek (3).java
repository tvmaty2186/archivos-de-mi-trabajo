package com.google.android.gms.internal.play_billing;

import defpackage.gha;
import defpackage.x7c;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzek {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i2, zzej zzejVar) throws zzgc {
        int iZzi = zzi(bArr, i2, zzejVar);
        int i3 = zzejVar.zza;
        if (i3 < 0) {
            x7c.s("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - iZzi) {
            x7c.s("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i3 == 0) {
            zzejVar.zzc = zzev.zza;
            return iZzi;
        }
        zzejVar.zzc = zzev.zzk(bArr, iZzi, i3);
        return iZzi + i3;
    }

    public static int zzb(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    public static int zzc(zzhl zzhlVar, byte[] bArr, int i2, int i3, int i4, zzej zzejVar) throws IOException {
        Object objZze = zzhlVar.zze();
        int iZzm = zzm(objZze, zzhlVar, bArr, i2, i3, i4, zzejVar);
        zzhlVar.zzf(objZze);
        zzejVar.zzc = objZze;
        return iZzm;
    }

    public static int zzd(zzhl zzhlVar, byte[] bArr, int i2, int i3, zzej zzejVar) throws IOException {
        Object objZze = zzhlVar.zze();
        int iZzn = zzn(objZze, zzhlVar, bArr, i2, i3, zzejVar);
        zzhlVar.zzf(objZze);
        zzejVar.zzc = objZze;
        return iZzn;
    }

    public static int zze(zzhl zzhlVar, int i2, byte[] bArr, int i3, int i4, zzfz zzfzVar, zzej zzejVar) throws IOException {
        int iZzd = zzd(zzhlVar, bArr, i3, i4, zzejVar);
        zzfzVar.add(zzejVar.zzc);
        while (iZzd < i4) {
            int iZzi = zzi(bArr, iZzd, zzejVar);
            if (i2 != zzejVar.zza) {
                break;
            }
            iZzd = zzd(zzhlVar, bArr, iZzi, i4, zzejVar);
            zzfzVar.add(zzejVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i2, zzfz zzfzVar, zzej zzejVar) throws IOException {
        zzfv zzfvVar = (zzfv) zzfzVar;
        int iZzi = zzi(bArr, i2, zzejVar);
        int i3 = zzejVar.zza + iZzi;
        while (iZzi < i3) {
            iZzi = zzi(bArr, iZzi, zzejVar);
            zzfvVar.zzg(zzejVar.zza);
        }
        if (iZzi == i3) {
            return iZzi;
        }
        x7c.s("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int zzg(byte[] bArr, int i2, zzej zzejVar) throws zzgc {
        int i3;
        int iZzi = zzi(bArr, i2, zzejVar);
        int i4 = zzejVar.zza;
        if (i4 < 0) {
            x7c.s("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i4 == 0) {
            zzejVar.zzc = "";
            return iZzi;
        }
        int i5 = zzin.zza;
        int length = bArr.length;
        if ((((length - iZzi) - i4) | iZzi | i4) < 0) {
            gha.o("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(iZzi), Integer.valueOf(i4)});
            return 0;
        }
        int i6 = iZzi + i4;
        char[] cArr = new char[i4];
        int i7 = 0;
        while (iZzi < i6) {
            byte b = bArr[iZzi];
            if (!zzij.zzd(b)) {
                break;
            }
            iZzi++;
            cArr[i7] = (char) b;
            i7++;
        }
        int i8 = i7;
        while (iZzi < i6) {
            int i9 = iZzi + 1;
            byte b2 = bArr[iZzi];
            if (zzij.zzd(b2)) {
                cArr[i8] = (char) b2;
                i8++;
                iZzi = i9;
                while (iZzi < i6) {
                    byte b3 = bArr[iZzi];
                    if (!zzij.zzd(b3)) {
                        break;
                    }
                    iZzi++;
                    cArr[i8] = (char) b3;
                    i8++;
                }
            } else {
                if (b2 < -32) {
                    if (i9 >= i6) {
                        x7c.s("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    i3 = i8 + 1;
                    iZzi += 2;
                    zzij.zzc(b2, bArr[i9], cArr, i8);
                } else if (b2 < -16) {
                    if (i9 >= i6 - 1) {
                        x7c.s("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    i3 = i8 + 1;
                    int i10 = iZzi + 2;
                    iZzi += 3;
                    zzij.zzb(b2, bArr[i9], bArr[i10], cArr, i8);
                } else {
                    if (i9 >= i6 - 2) {
                        x7c.s("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    byte b4 = bArr[i9];
                    int i11 = iZzi + 3;
                    byte b5 = bArr[iZzi + 2];
                    iZzi += 4;
                    zzij.zza(b2, b4, b5, bArr[i11], cArr, i8);
                    i8 += 2;
                }
                i8 = i3;
            }
        }
        zzejVar.zzc = new String(cArr, 0, i8);
        return i6;
    }

    public static int zzh(int i2, byte[] bArr, int i3, int i4, zzic zzicVar, zzej zzejVar) throws zzgc {
        if ((i2 >>> 3) == 0) {
            x7c.s("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzl = zzl(bArr, i3, zzejVar);
            zzicVar.zzj(i2, Long.valueOf(zzejVar.zzb));
            return iZzl;
        }
        if (i5 == 1) {
            zzicVar.zzj(i2, Long.valueOf(zzp(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzi = zzi(bArr, i3, zzejVar);
            int i6 = zzejVar.zza;
            if (i6 < 0) {
                x7c.s("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - iZzi) {
                x7c.s("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                zzicVar.zzj(i2, zzev.zza);
            } else {
                zzicVar.zzj(i2, zzev.zzk(bArr, iZzi, i6));
            }
            return iZzi + i6;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                zzicVar.zzj(i2, Integer.valueOf(zzb(bArr, i3)));
                return i3 + 4;
            }
            x7c.s("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i2 & (-8)) | 4;
        zzic zzicVarZzf = zzic.zzf();
        int i8 = zzejVar.zze + 1;
        zzejVar.zze = i8;
        zzq(i8);
        int i9 = 0;
        while (i3 < i4) {
            int iZzi2 = zzi(bArr, i3, zzejVar);
            int i10 = zzejVar.zza;
            if (i10 == i7) {
                i9 = i10;
                i3 = iZzi2;
                break;
            }
            i3 = zzh(i10, bArr, iZzi2, i4, zzicVarZzf, zzejVar);
            i9 = i10;
        }
        zzejVar.zze--;
        if (i3 > i4 || i9 != i7) {
            x7c.s("Failed to parse the message.");
            return 0;
        }
        zzicVar.zzj(i2, zzicVarZzf);
        return i3;
    }

    public static int zzi(byte[] bArr, int i2, zzej zzejVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return zzj(b, bArr, i3, zzejVar);
        }
        zzejVar.zza = b;
        return i3;
    }

    public static int zzj(int i2, byte[] bArr, int i3, zzej zzejVar) {
        byte b = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b >= 0) {
            zzejVar.zza = i5 | (b << 7);
            return i4;
        }
        int i6 = i5 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzejVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zzejVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zzejVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzejVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zzk(int i2, byte[] bArr, int i3, int i4, zzfz zzfzVar, zzej zzejVar) {
        zzfv zzfvVar = (zzfv) zzfzVar;
        int iZzi = zzi(bArr, i3, zzejVar);
        zzfvVar.zzg(zzejVar.zza);
        while (iZzi < i4) {
            int iZzi2 = zzi(bArr, iZzi, zzejVar);
            if (i2 != zzejVar.zza) {
                break;
            }
            iZzi = zzi(bArr, iZzi2, zzejVar);
            zzfvVar.zzg(zzejVar.zza);
        }
        return iZzi;
    }

    public static int zzl(byte[] bArr, int i2, zzej zzejVar) {
        long j = bArr[i2];
        int i3 = i2 + 1;
        if (j >= 0) {
            zzejVar.zzb = j;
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
        zzejVar.zzb = j2;
        return i4;
    }

    public static int zzm(Object obj, zzhl zzhlVar, byte[] bArr, int i2, int i3, int i4, zzej zzejVar) throws IOException {
        int i5 = zzejVar.zze + 1;
        zzejVar.zze = i5;
        zzq(i5);
        int iZzc = ((zzhe) zzhlVar).zzc(obj, bArr, i2, i3, i4, zzejVar);
        zzejVar.zze--;
        zzejVar.zzc = obj;
        return iZzc;
    }

    public static int zzn(Object obj, zzhl zzhlVar, byte[] bArr, int i2, int i3, zzej zzejVar) throws IOException {
        int iZzj = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZzj = zzj(i4, bArr, iZzj, zzejVar);
            i4 = zzejVar.zza;
        }
        int i5 = iZzj;
        if (i4 < 0 || i4 > i3 - i5) {
            x7c.s("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = zzejVar.zze + 1;
        zzejVar.zze = i6;
        zzq(i6);
        int i7 = i5 + i4;
        zzhlVar.zzh(obj, bArr, i5, i7, zzejVar);
        zzejVar.zze--;
        zzejVar.zzc = obj;
        return i7;
    }

    public static int zzo(int i2, byte[] bArr, int i3, int i4, zzej zzejVar) throws zzgc {
        if ((i2 >>> 3) == 0) {
            x7c.s("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return zzl(bArr, i3, zzejVar);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return zzi(bArr, i3, zzejVar) + zzejVar.zza;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            x7c.s("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = zzi(bArr, i3, zzejVar);
            i7 = zzejVar.zza;
            if (i7 == i6) {
                break;
            }
            i3 = zzo(i7, bArr, i3, i4, zzejVar);
        }
        if (i3 <= i4 && i7 == i6) {
            return i3;
        }
        x7c.s("Failed to parse the message.");
        return 0;
    }

    public static long zzp(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    private static void zzq(int i2) throws zzgc {
        if (i2 < zzb) {
            return;
        }
        x7c.s("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}

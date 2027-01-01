package com.google.ads.interactivemedia.v3.internal;

import defpackage.x7c;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzabk {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i2, zzabj zzabjVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return zzb(b, bArr, i3, zzabjVar);
        }
        zzabjVar.zza = b;
        return i3;
    }

    public static int zzb(int i2, byte[] bArr, int i3, zzabj zzabjVar) {
        byte b = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b >= 0) {
            zzabjVar.zza = i5 | (b << 7);
            return i4;
        }
        int i6 = i5 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzabjVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zzabjVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zzabjVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzabjVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zzc(byte[] bArr, int i2, zzabj zzabjVar) {
        long j = bArr[i2];
        int i3 = i2 + 1;
        if (j >= 0) {
            zzabjVar.zzb = j;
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
        zzabjVar.zzb = j2;
        return i4;
    }

    public static int zzd(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    public static long zze(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public static int zzf(byte[] bArr, int i2, zzabj zzabjVar) throws zzadd {
        int iZza = zza(bArr, i2, zzabjVar);
        int i3 = zzabjVar.zza;
        if (i3 < 0) {
            x7c.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - iZza) {
            x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i3 == 0) {
            zzabjVar.zzc = zzabt.zzb;
            return iZza;
        }
        zzabjVar.zzc = zzabt.zzn(bArr, iZza, i3);
        return iZza + i3;
    }

    public static int zzg(zzaem zzaemVar, byte[] bArr, int i2, int i3, zzabj zzabjVar) throws IOException {
        Object objZza = zzaemVar.zza();
        int iZzi = zzi(objZza, zzaemVar, bArr, i2, i3, zzabjVar);
        zzaemVar.zzk(objZza);
        zzabjVar.zzc = objZza;
        return iZzi;
    }

    public static int zzh(zzaem zzaemVar, byte[] bArr, int i2, int i3, int i4, zzabj zzabjVar) throws IOException {
        Object objZza = zzaemVar.zza();
        int iZzj = zzj(objZza, zzaemVar, bArr, i2, i3, i4, zzabjVar);
        zzaemVar.zzk(objZza);
        zzabjVar.zzc = objZza;
        return iZzj;
    }

    public static int zzi(Object obj, zzaem zzaemVar, byte[] bArr, int i2, int i3, zzabj zzabjVar) throws IOException {
        int iZzb = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZzb = zzb(i4, bArr, iZzb, zzabjVar);
            i4 = zzabjVar.zza;
        }
        int i5 = iZzb;
        if (i4 < 0 || i4 > i3 - i5) {
            x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = zzabjVar.zze + 1;
        zzabjVar.zze = i6;
        zzo(i6);
        int i7 = i5 + i4;
        zzaemVar.zzj(obj, bArr, i5, i7, zzabjVar);
        zzabjVar.zze--;
        zzabjVar.zzc = obj;
        return i7;
    }

    public static int zzj(Object obj, zzaem zzaemVar, byte[] bArr, int i2, int i3, int i4, zzabj zzabjVar) throws IOException {
        int i5 = zzabjVar.zze + 1;
        zzabjVar.zze = i5;
        zzo(i5);
        int iZzi = ((zzaea) zzaemVar).zzi(obj, bArr, i2, i3, i4, zzabjVar);
        zzabjVar.zze--;
        zzabjVar.zzc = obj;
        return iZzi;
    }

    public static int zzk(int i2, byte[] bArr, int i3, int i4, zzada zzadaVar, zzabj zzabjVar) {
        zzact zzactVar = (zzact) zzadaVar;
        int iZza = zza(bArr, i3, zzabjVar);
        zzactVar.zzh(zzabjVar.zza);
        while (iZza < i4) {
            int iZza2 = zza(bArr, iZza, zzabjVar);
            if (i2 != zzabjVar.zza) {
                break;
            }
            iZza = zza(bArr, iZza2, zzabjVar);
            zzactVar.zzh(zzabjVar.zza);
        }
        return iZza;
    }

    public static int zzl(byte[] bArr, int i2, zzada zzadaVar, zzabj zzabjVar) throws IOException {
        zzact zzactVar = (zzact) zzadaVar;
        int iZza = zza(bArr, i2, zzabjVar);
        int i3 = zzabjVar.zza + iZza;
        while (iZza < i3) {
            iZza = zza(bArr, iZza, zzabjVar);
            zzactVar.zzh(zzabjVar.zza);
        }
        if (iZza == i3) {
            return iZza;
        }
        x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int zzm(zzaem zzaemVar, int i2, byte[] bArr, int i3, int i4, zzada zzadaVar, zzabj zzabjVar) throws IOException {
        int iZzg = zzg(zzaemVar, bArr, i3, i4, zzabjVar);
        zzadaVar.add(zzabjVar.zzc);
        while (iZzg < i4) {
            int iZza = zza(bArr, iZzg, zzabjVar);
            if (i2 != zzabjVar.zza) {
                break;
            }
            iZzg = zzg(zzaemVar, bArr, iZza, i4, zzabjVar);
            zzadaVar.add(zzabjVar.zzc);
        }
        return iZzg;
    }

    public static int zzn(int i2, byte[] bArr, int i3, int i4, zzaey zzaeyVar, zzabj zzabjVar) throws zzadd {
        if ((i2 >>> 3) == 0) {
            x7c.k("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzc = zzc(bArr, i3, zzabjVar);
            zzaeyVar.zzk(i2, Long.valueOf(zzabjVar.zzb));
            return iZzc;
        }
        if (i5 == 1) {
            zzaeyVar.zzk(i2, Long.valueOf(zze(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZza = zza(bArr, i3, zzabjVar);
            int i6 = zzabjVar.zza;
            if (i6 < 0) {
                x7c.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - iZza) {
                x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                zzaeyVar.zzk(i2, zzabt.zzb);
            } else {
                zzaeyVar.zzk(i2, zzabt.zzn(bArr, iZza, i6));
            }
            return iZza + i6;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                zzaeyVar.zzk(i2, Integer.valueOf(zzd(bArr, i3)));
                return i3 + 4;
            }
            x7c.k("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i2 & (-8)) | 4;
        zzaey zzaeyVarZzb = zzaey.zzb();
        int i8 = zzabjVar.zze + 1;
        zzabjVar.zze = i8;
        zzo(i8);
        int i9 = 0;
        while (i3 < i4) {
            int iZza2 = zza(bArr, i3, zzabjVar);
            int i10 = zzabjVar.zza;
            if (i10 == i7) {
                i9 = i10;
                i3 = iZza2;
                break;
            }
            i3 = zzn(i10, bArr, iZza2, i4, zzaeyVarZzb, zzabjVar);
            i9 = i10;
        }
        zzabjVar.zze--;
        if (i3 > i4 || i9 != i7) {
            x7c.k("Failed to parse the message.");
            return 0;
        }
        zzaeyVar.zzk(i2, zzaeyVarZzb);
        return i3;
    }

    private static void zzo(int i2) throws zzadd {
        if (i2 < zzb) {
            return;
        }
        x7c.k("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}

package com.google.android.gms.internal.pal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzabm {
    public static int zza(byte[] bArr, int i2, zzabl zzablVar) throws zzadi {
        int iZzj = zzj(bArr, i2, zzablVar);
        int i3 = zzablVar.zza;
        if (i3 < 0) {
            throw zzadi.zzf();
        }
        if (i3 > bArr.length - iZzj) {
            throw zzadi.zzi();
        }
        if (i3 == 0) {
            zzablVar.zzc = zzaby.zzb;
            return iZzj;
        }
        zzablVar.zzc = zzaby.zzo(bArr, iZzj, i3);
        return iZzj + i3;
    }

    public static int zzb(byte[] bArr, int i2) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static int zzc(zzaer zzaerVar, byte[] bArr, int i2, int i3, int i4, zzabl zzablVar) throws IOException {
        zzaei zzaeiVar = (zzaei) zzaerVar;
        Object objZze = zzaeiVar.zze();
        int iZzc = zzaeiVar.zzc(objZze, bArr, i2, i3, i4, zzablVar);
        zzaeiVar.zzf(objZze);
        zzablVar.zzc = objZze;
        return iZzc;
    }

    public static int zzd(zzaer zzaerVar, byte[] bArr, int i2, int i3, zzabl zzablVar) throws IOException {
        int iZzk = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZzk = zzk(i4, bArr, iZzk, zzablVar);
            i4 = zzablVar.zza;
        }
        int i5 = iZzk;
        if (i4 < 0 || i4 > i3 - i5) {
            throw zzadi.zzi();
        }
        Object objZze = zzaerVar.zze();
        int i6 = i5 + i4;
        zzaerVar.zzi(objZze, bArr, i5, i6, zzablVar);
        zzaerVar.zzf(objZze);
        zzablVar.zzc = objZze;
        return i6;
    }

    public static int zze(zzaer zzaerVar, int i2, byte[] bArr, int i3, int i4, zzadf zzadfVar, zzabl zzablVar) throws IOException {
        int iZzd = zzd(zzaerVar, bArr, i3, i4, zzablVar);
        zzadfVar.add(zzablVar.zzc);
        while (iZzd < i4) {
            int iZzj = zzj(bArr, iZzd, zzablVar);
            if (i2 != zzablVar.zza) {
                break;
            }
            iZzd = zzd(zzaerVar, bArr, iZzj, i4, zzablVar);
            zzadfVar.add(zzablVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i2, zzadf zzadfVar, zzabl zzablVar) throws IOException {
        zzada zzadaVar = (zzada) zzadfVar;
        int iZzj = zzj(bArr, i2, zzablVar);
        int i3 = zzablVar.zza + iZzj;
        while (iZzj < i3) {
            iZzj = zzj(bArr, iZzj, zzablVar);
            zzadaVar.zzg(zzablVar.zza);
        }
        if (iZzj == i3) {
            return iZzj;
        }
        throw zzadi.zzi();
    }

    public static int zzg(byte[] bArr, int i2, zzabl zzablVar) throws zzadi {
        int iZzj = zzj(bArr, i2, zzablVar);
        int i3 = zzablVar.zza;
        if (i3 < 0) {
            throw zzadi.zzf();
        }
        if (i3 == 0) {
            zzablVar.zzc = "";
            return iZzj;
        }
        zzablVar.zzc = new String(bArr, iZzj, i3, zzadg.zzb);
        return iZzj + i3;
    }

    public static int zzh(byte[] bArr, int i2, zzabl zzablVar) throws zzadi {
        int iZzj = zzj(bArr, i2, zzablVar);
        int i3 = zzablVar.zza;
        if (i3 < 0) {
            throw zzadi.zzf();
        }
        if (i3 == 0) {
            zzablVar.zzc = "";
            return iZzj;
        }
        zzablVar.zzc = zzafx.zzd(bArr, iZzj, i3);
        return iZzj + i3;
    }

    public static int zzi(int i2, byte[] bArr, int i3, int i4, zzafj zzafjVar, zzabl zzablVar) throws zzadi {
        if ((i2 >>> 3) == 0) {
            throw zzadi.zzc();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzm = zzm(bArr, i3, zzablVar);
            zzafjVar.zzh(i2, Long.valueOf(zzablVar.zzb));
            return iZzm;
        }
        if (i5 == 1) {
            zzafjVar.zzh(i2, Long.valueOf(zzn(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzj = zzj(bArr, i3, zzablVar);
            int i6 = zzablVar.zza;
            if (i6 < 0) {
                throw zzadi.zzf();
            }
            if (i6 > bArr.length - iZzj) {
                throw zzadi.zzi();
            }
            if (i6 == 0) {
                zzafjVar.zzh(i2, zzaby.zzb);
            } else {
                zzafjVar.zzh(i2, zzaby.zzo(bArr, iZzj, i6));
            }
            return iZzj + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw zzadi.zzc();
            }
            zzafjVar.zzh(i2, Integer.valueOf(zzb(bArr, i3)));
            return i3 + 4;
        }
        int i7 = (i2 & (-8)) | 4;
        zzafj zzafjVarZze = zzafj.zze();
        int i8 = 0;
        while (i3 < i4) {
            int iZzj2 = zzj(bArr, i3, zzablVar);
            i8 = zzablVar.zza;
            if (i8 == i7) {
                i3 = iZzj2;
                break;
            }
            i3 = zzi(i8, bArr, iZzj2, i4, zzafjVarZze, zzablVar);
        }
        if (i3 > i4 || i8 != i7) {
            throw zzadi.zzg();
        }
        zzafjVar.zzh(i2, zzafjVarZze);
        return i3;
    }

    public static int zzj(byte[] bArr, int i2, zzabl zzablVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return zzk(b, bArr, i3, zzablVar);
        }
        zzablVar.zza = b;
        return i3;
    }

    public static int zzk(int i2, byte[] bArr, int i3, zzabl zzablVar) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b = bArr[i3];
        if (b >= 0) {
            zzablVar.zza = i4 | (b << 7);
            return i5;
        }
        int i6 = i4 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i5];
        if (b2 >= 0) {
            zzablVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zzablVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zzablVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzablVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zzl(int i2, byte[] bArr, int i3, int i4, zzadf zzadfVar, zzabl zzablVar) {
        zzada zzadaVar = (zzada) zzadfVar;
        int iZzj = zzj(bArr, i3, zzablVar);
        zzadaVar.zzg(zzablVar.zza);
        while (iZzj < i4) {
            int iZzj2 = zzj(bArr, iZzj, zzablVar);
            if (i2 != zzablVar.zza) {
                break;
            }
            iZzj = zzj(bArr, iZzj2, zzablVar);
            zzadaVar.zzg(zzablVar.zza);
        }
        return iZzj;
    }

    public static int zzm(byte[] bArr, int i2, zzabl zzablVar) {
        int i3 = i2 + 1;
        long j = bArr[i2];
        if (j >= 0) {
            zzablVar.zzb = j;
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
        zzablVar.zzb = j2;
        return i4;
    }

    public static long zzn(byte[] bArr, int i2) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }
}

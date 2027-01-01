package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziu {
    private static volatile int zza = 100;

    public static int zza(int i2, byte[] bArr, int i3, int i4, zzmx zzmxVar, zzit zzitVar) throws zzkp {
        if ((i2 >>> 3) == 0) {
            throw zzkp.zzc();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzd = zzd(bArr, i3, zzitVar);
            zzmxVar.zza(i2, Long.valueOf(zzitVar.zzb));
            return iZzd;
        }
        if (i5 == 1) {
            zzmxVar.zza(i2, Long.valueOf(zzd(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzc = zzc(bArr, i3, zzitVar);
            int i6 = zzitVar.zza;
            if (i6 < 0) {
                throw zzkp.zzf();
            }
            if (i6 > bArr.length - iZzc) {
                throw zzkp.zzi();
            }
            if (i6 == 0) {
                zzmxVar.zza(i2, zziy.zza);
            } else {
                zzmxVar.zza(i2, zziy.zza(bArr, iZzc, i6));
            }
            return iZzc + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw zzkp.zzc();
            }
            zzmxVar.zza(i2, Integer.valueOf(zzc(bArr, i3)));
            return i3 + 4;
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        int i7 = (i2 & (-8)) | 4;
        int i8 = zzitVar.zze + 1;
        zzitVar.zze = i8;
        zza(i8);
        int i9 = 0;
        while (i3 < i4) {
            int iZzc2 = zzc(bArr, i3, zzitVar);
            i9 = zzitVar.zza;
            if (i9 == i7) {
                i3 = iZzc2;
                break;
            }
            i3 = zza(i9, bArr, iZzc2, i4, zzmxVarZzd, zzitVar);
        }
        zzitVar.zze--;
        if (i3 > i4 || i9 != i7) {
            throw zzkp.zzg();
        }
        zzmxVar.zza(i2, zzmxVarZzd);
        return i3;
    }

    public static int zzb(zzme<?> zzmeVar, int i2, byte[] bArr, int i3, int i4, zzkm<?> zzkmVar, zzit zzitVar) throws IOException {
        int iZza = zza(zzmeVar, bArr, i3, i4, zzitVar);
        zzkmVar.add(zzitVar.zzc);
        while (iZza < i4) {
            int iZzc = zzc(bArr, iZza, zzitVar);
            if (i2 != zzitVar.zza) {
                break;
            }
            iZza = zza(zzmeVar, bArr, iZzc, i4, zzitVar);
            zzkmVar.add(zzitVar.zzc);
        }
        return iZza;
    }

    public static int zzc(byte[] bArr, int i2) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static long zzd(byte[] bArr, int i2) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static float zzb(byte[] bArr, int i2) {
        return Float.intBitsToFloat(zzc(bArr, i2));
    }

    public static int zzb(byte[] bArr, int i2, zzit zzitVar) throws zzkp {
        int iZzc = zzc(bArr, i2, zzitVar);
        int i3 = zzitVar.zza;
        if (i3 < 0) {
            throw zzkp.zzf();
        }
        if (i3 == 0) {
            zzitVar.zzc = "";
            return iZzc;
        }
        zzitVar.zzc = zzna.zzb(bArr, iZzc, i3);
        return iZzc + i3;
    }

    public static int zzc(byte[] bArr, int i2, zzit zzitVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzitVar.zza = b;
            return i3;
        }
        return zza(b, bArr, i3, zzitVar);
    }

    public static int zzd(byte[] bArr, int i2, zzit zzitVar) {
        int i3 = i2 + 1;
        long j = bArr[i2];
        if (j >= 0) {
            zzitVar.zzb = j;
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
        zzitVar.zzb = j2;
        return i4;
    }

    public static int zza(byte[] bArr, int i2, zzit zzitVar) throws zzkp {
        int iZzc = zzc(bArr, i2, zzitVar);
        int i3 = zzitVar.zza;
        if (i3 >= 0) {
            if (i3 > bArr.length - iZzc) {
                throw zzkp.zzi();
            }
            if (i3 == 0) {
                zzitVar.zzc = zziy.zza;
                return iZzc;
            }
            zzitVar.zzc = zziy.zza(bArr, iZzc, i3);
            return iZzc + i3;
        }
        throw zzkp.zzf();
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4, Object obj, zzlm zzlmVar, zzmu<zzmx, zzmx> zzmuVar, zzit zzitVar) throws IOException {
        if (zzitVar.zzd.zza(zzlmVar, i2 >>> 3) == null) {
            return zza(i2, bArr, i3, i4, zzlq.zzc(obj), zzitVar);
        }
        zzkg.zzb zzbVar = (zzkg.zzb) obj;
        zzbVar.zza();
        zzjw<zzkg.zze> zzjwVar = zzbVar.zzc;
        throw new NoSuchMethodError();
    }

    private static <T> int zza(zzme<T> zzmeVar, byte[] bArr, int i2, int i3, int i4, zzit zzitVar) throws IOException {
        T tZza = zzmeVar.zza();
        int iZza = zza(tZza, zzmeVar, bArr, i2, i3, i4, zzitVar);
        zzmeVar.zzd(tZza);
        zzitVar.zzc = tZza;
        return iZza;
    }

    public static int zza(zzme<?> zzmeVar, int i2, byte[] bArr, int i3, int i4, zzkm<Object> zzkmVar, zzit zzitVar) throws IOException {
        int i5 = (i2 & (-8)) | 4;
        int iZza = zza(zzmeVar, bArr, i3, i4, i5, zzitVar);
        zzkmVar.add(zzitVar.zzc);
        while (iZza < i4) {
            int iZzc = zzc(bArr, iZza, zzitVar);
            if (i2 != zzitVar.zza) {
                break;
            }
            iZza = zza(zzmeVar, bArr, iZzc, i4, i5, zzitVar);
            zzkmVar.add(zzitVar.zzc);
        }
        return iZza;
    }

    public static <T> int zza(zzme<T> zzmeVar, byte[] bArr, int i2, int i3, zzit zzitVar) throws IOException {
        T tZza = zzmeVar.zza();
        int iZza = zza(tZza, zzmeVar, bArr, i2, i3, zzitVar);
        zzmeVar.zzd(tZza);
        zzitVar.zzc = tZza;
        return iZza;
    }

    public static int zza(byte[] bArr, int i2, zzkm<?> zzkmVar, zzit zzitVar) throws IOException {
        zzkh zzkhVar = (zzkh) zzkmVar;
        int iZzc = zzc(bArr, i2, zzitVar);
        int i3 = zzitVar.zza + iZzc;
        while (iZzc < i3) {
            iZzc = zzc(bArr, iZzc, zzitVar);
            zzkhVar.zzd(zzitVar.zza);
        }
        if (iZzc == i3) {
            return iZzc;
        }
        throw zzkp.zzi();
    }

    public static double zza(byte[] bArr, int i2) {
        return Double.longBitsToDouble(zzd(bArr, i2));
    }

    public static int zza(int i2, byte[] bArr, int i3, zzit zzitVar) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b = bArr[i3];
        if (b >= 0) {
            zzitVar.zza = i4 | (b << 7);
            return i5;
        }
        int i6 = i4 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i5];
        if (b2 >= 0) {
            zzitVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zzitVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zzitVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzitVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4, zzkm<?> zzkmVar, zzit zzitVar) {
        zzkh zzkhVar = (zzkh) zzkmVar;
        int iZzc = zzc(bArr, i3, zzitVar);
        zzkhVar.zzd(zzitVar.zza);
        while (iZzc < i4) {
            int iZzc2 = zzc(bArr, iZzc, zzitVar);
            if (i2 != zzitVar.zza) {
                break;
            }
            iZzc = zzc(bArr, iZzc2, zzitVar);
            zzkhVar.zzd(zzitVar.zza);
        }
        return iZzc;
    }

    public static <T> int zza(Object obj, zzme<T> zzmeVar, byte[] bArr, int i2, int i3, int i4, zzit zzitVar) throws IOException {
        int i5 = zzitVar.zze + 1;
        zzitVar.zze = i5;
        zza(i5);
        int iZza = ((zzlq) zzmeVar).zza(obj, bArr, i2, i3, i4, zzitVar);
        zzitVar.zze--;
        zzitVar.zzc = obj;
        return iZza;
    }

    public static <T> int zza(Object obj, zzme<T> zzmeVar, byte[] bArr, int i2, int i3, zzit zzitVar) throws IOException {
        int iZza = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZza = zza(i4, bArr, iZza, zzitVar);
            i4 = zzitVar.zza;
        }
        int i5 = iZza;
        if (i4 >= 0 && i4 <= i3 - i5) {
            int i6 = zzitVar.zze + 1;
            zzitVar.zze = i6;
            zza(i6);
            int i7 = i5 + i4;
            zzmeVar.zza(obj, bArr, i5, i7, zzitVar);
            zzitVar.zze--;
            zzitVar.zzc = obj;
            return i7;
        }
        throw zzkp.zzi();
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4, zzit zzitVar) throws zzkp {
        if ((i2 >>> 3) == 0) {
            throw zzkp.zzc();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return zzd(bArr, i3, zzitVar);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return zzc(bArr, i3, zzitVar) + zzitVar.zza;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            throw zzkp.zzc();
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = zzc(bArr, i3, zzitVar);
            i7 = zzitVar.zza;
            if (i7 == i6) {
                break;
            }
            i3 = zza(i7, bArr, i3, i4, zzitVar);
        }
        if (i3 > i4 || i7 != i6) {
            throw zzkp.zzg();
        }
        return i3;
    }

    private static void zza(int i2) throws zzkp {
        if (i2 >= zza) {
            throw zzkp.zzh();
        }
    }
}

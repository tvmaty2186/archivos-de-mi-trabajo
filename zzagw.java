package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagw {
    public static boolean zza(zzey zzeyVar, zzahb zzahbVar, int i2, zzagv zzagvVar) {
        int iZzg = zzeyVar.zzg();
        long jZzz = zzeyVar.zzz();
        long j = jZzz >>> 16;
        if (j != i2) {
            return false;
        }
        boolean z = (j & 1) == 1;
        long j2 = jZzz >> 12;
        long j3 = jZzz >> 8;
        long j4 = jZzz >> 4;
        long j5 = jZzz >> 1;
        long j6 = jZzz & 1;
        int i3 = (int) (j4 & 15);
        if (i3 <= 7) {
            if (i3 != zzahbVar.zzg - 1) {
                return false;
            }
        } else if (i3 > 10 || zzahbVar.zzg != 2) {
            return false;
        }
        int i4 = (int) (j5 & 7);
        if ((i4 != 0 && i4 != zzahbVar.zzi) || j6 == 1 || !zzd(zzeyVar, zzahbVar, z, zzagvVar)) {
            return false;
        }
        long j7 = zzagvVar.zza;
        int iZzc = zzc(zzeyVar, (int) (j2 & 15));
        long j8 = zzahbVar.zzj;
        boolean z2 = j8 == 0 || j7 + ((long) iZzc) >= j8;
        if (iZzc == -1) {
            return false;
        }
        if ((!z2 && iZzc < zzahbVar.zza) || iZzc > zzahbVar.zzb) {
            return false;
        }
        int i5 = zzahbVar.zze;
        int i6 = (int) (j3 & 15);
        if (i6 != 0) {
            if (i6 <= 11) {
                if (i6 != zzahbVar.zzf) {
                    return false;
                }
            } else if (i6 == 12) {
                if (zzeyVar.zzs() * 1000 != i5) {
                    return false;
                }
            } else {
                if (i6 > 14) {
                    return false;
                }
                int iZzt = zzeyVar.zzt();
                if (i6 == 14) {
                    iZzt *= 10;
                }
                if (iZzt != i5) {
                    return false;
                }
            }
        }
        if (zzeyVar.zzs() != zzfq.zzN(zzeyVar.zzi(), iZzg, zzeyVar.zzg() - 1, 0)) {
            return false;
        }
        if (zzeyVar.zzd() != 0) {
            int iZzn = zzeyVar.zzn();
            if ((iZzn & 128) != 0) {
                return false;
            }
            int i7 = (iZzn & 126) >> 1;
            if ((i7 >= 2 && i7 <= 7) || (i7 >= 13 && i7 <= 31)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 57);
                sb.append("Ignoring frame where first subframe has a reserved type: ");
                sb.append(i7);
                zzeh.zzb("FlacFrameReader", sb.toString());
                return false;
            }
        }
        return true;
    }

    public static long zzb(zzagp zzagpVar, zzahb zzahbVar) throws IOException {
        zzagpVar.zzl();
        zzagpVar.zzk(1);
        byte[] bArr = new byte[1];
        zzagpVar.zzi(bArr, 0, 1);
        int i2 = bArr[0] & 1;
        boolean z = 1 == i2;
        zzagpVar.zzk(2);
        int i3 = 1 != i2 ? 6 : 7;
        zzey zzeyVar = new zzey(i3);
        zzeyVar.zzf(zzags.zzb(zzagpVar, zzeyVar.zzi(), 0, i3));
        zzagpVar.zzl();
        zzagv zzagvVar = new zzagv();
        if (zzd(zzeyVar, zzahbVar, z, zzagvVar)) {
            return zzagvVar.zza;
        }
        throw zzat.zzb(null, null);
    }

    public static int zzc(zzey zzeyVar, int i2) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return zzeyVar.zzs() + 1;
            case 7:
                return zzeyVar.zzt() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    private static boolean zzd(zzey zzeyVar, zzahb zzahbVar, boolean z, zzagv zzagvVar) {
        try {
            long jZzO = zzeyVar.zzO();
            if (!z) {
                jZzO *= (long) zzahbVar.zzb;
            }
            long j = zzahbVar.zzj;
            if (j != 0 && jZzO > j) {
                return false;
            }
            zzagvVar.zza = jZzO;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}

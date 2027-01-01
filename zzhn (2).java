package com.google.android.gms.internal.play_billing;

import defpackage.k5c;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhn {
    public static final /* synthetic */ int zza = 0;
    private static final zzib zzb;

    static {
        int i2 = zzei.zza;
        zzb = new zzid();
    }

    public static void zzA(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzB(i2, list, z);
    }

    public static void zzB(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzD(i2, list, z);
    }

    public static void zzC(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzF(i2, list, z);
    }

    public static void zzD(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzK(i2, list, z);
    }

    public static void zzE(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzM(i2, list, z);
    }

    public static boolean zzF(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Deprecated
    public static int zza(int i2, zzhb zzhbVar, zzhl zzhlVar) {
        int iZzy = zzfc.zzy(i2 << 3);
        return ((zzeg) zzhbVar).zzi(zzhlVar) + iZzy + iZzy;
    }

    public static int zzb(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfv)) {
            int iZzz = 0;
            while (i2 < size) {
                iZzz += zzfc.zzz(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzz;
        }
        zzfv zzfvVar = (zzfv) list;
        int iZzz2 = 0;
        while (i2 < size) {
            iZzz2 += zzfc.zzz(zzfvVar.zze(i2));
            i2++;
        }
        return iZzz2;
    }

    public static int zzc(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzfc.zzy(i2 << 3) + 4) * size;
    }

    public static int zzd(List list) {
        return list.size() * 4;
    }

    public static int zze(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzfc.zzy(i2 << 3) + 8) * size;
    }

    public static int zzf(List list) {
        return list.size() * 8;
    }

    public static int zzg(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfv)) {
            int iZzz = 0;
            while (i2 < size) {
                iZzz += zzfc.zzz(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzz;
        }
        zzfv zzfvVar = (zzfv) list;
        int iZzz2 = 0;
        while (i2 < size) {
            iZzz2 += zzfc.zzz(zzfvVar.zze(i2));
            i2++;
        }
        return iZzz2;
    }

    public static int zzh(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgp)) {
            int iZzz = 0;
            while (i2 < size) {
                iZzz += zzfc.zzz(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzz;
        }
        zzgp zzgpVar = (zzgp) list;
        int iZzz2 = 0;
        while (i2 < size) {
            iZzz2 += zzfc.zzz(zzgpVar.zze(i2));
            i2++;
        }
        return iZzz2;
    }

    public static int zzi(int i2, Object obj, zzhl zzhlVar) {
        int i3 = i2 << 3;
        if (obj instanceof zzgi) {
            int iZzy = zzfc.zzy(i3);
            int iZza = ((zzgi) obj).zza();
            return k5c.C(iZza, iZza, iZzy);
        }
        int iZzy2 = zzfc.zzy(i3);
        int iZzi = ((zzeg) obj).zzi(zzhlVar);
        return k5c.C(iZzi, iZzi, iZzy2);
    }

    public static int zzj(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfv)) {
            int iZzy = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iZzy += zzfc.zzy((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return iZzy;
        }
        zzfv zzfvVar = (zzfv) list;
        int iZzy2 = 0;
        while (i2 < size) {
            int iZze = zzfvVar.zze(i2);
            iZzy2 += zzfc.zzy((iZze >> 31) ^ (iZze + iZze));
            i2++;
        }
        return iZzy2;
    }

    public static int zzk(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgp)) {
            int iZzz = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iZzz += zzfc.zzz((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return iZzz;
        }
        zzgp zzgpVar = (zzgp) list;
        int iZzz2 = 0;
        while (i2 < size) {
            long jZze = zzgpVar.zze(i2);
            iZzz2 += zzfc.zzz((jZze >> 63) ^ (jZze + jZze));
            i2++;
        }
        return iZzz2;
    }

    public static int zzl(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfv)) {
            int iZzy = 0;
            while (i2 < size) {
                iZzy += zzfc.zzy(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzy;
        }
        zzfv zzfvVar = (zzfv) list;
        int iZzy2 = 0;
        while (i2 < size) {
            iZzy2 += zzfc.zzy(zzfvVar.zze(i2));
            i2++;
        }
        return iZzy2;
    }

    public static int zzm(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgp)) {
            int iZzz = 0;
            while (i2 < size) {
                iZzz += zzfc.zzz(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzz;
        }
        zzgp zzgpVar = (zzgp) list;
        int iZzz2 = 0;
        while (i2 < size) {
            iZzz2 += zzfc.zzz(zzgpVar.zze(i2));
            i2++;
        }
        return iZzz2;
    }

    public static zzib zzn() {
        return zzb;
    }

    public static Object zzo(Object obj, int i2, int i3, Object obj2, zzib zzibVar) {
        if (obj2 == null) {
            obj2 = zzibVar.zza(obj);
        }
        ((zzic) obj2).zzj(i2 << 3, Long.valueOf(i3));
        return obj2;
    }

    public static void zzp(zzfi zzfiVar, Object obj, Object obj2) {
        if (((zzfr) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzq(zzib zzibVar, Object obj, Object obj2) {
        zzfu zzfuVar = (zzfu) obj;
        zzic zzicVarZze = zzfuVar.zzc;
        zzic zzicVar = ((zzfu) obj2).zzc;
        if (!zzic.zzc().equals(zzicVar)) {
            if (zzic.zzc().equals(zzicVarZze)) {
                zzicVarZze = zzic.zze(zzicVarZze, zzicVar);
            } else {
                zzicVarZze.zzd(zzicVar);
            }
        }
        zzfuVar.zzc = zzicVarZze;
    }

    public static void zzr(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzc(i2, list, z);
    }

    public static void zzs(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzg(i2, list, z);
    }

    public static void zzt(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzj(i2, list, z);
    }

    public static void zzu(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzl(i2, list, z);
    }

    public static void zzv(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzn(i2, list, z);
    }

    public static void zzw(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzp(i2, list, z);
    }

    public static void zzx(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzs(i2, list, z);
    }

    public static void zzy(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzu(i2, list, z);
    }

    public static void zzz(int i2, List list, zzit zzitVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzz(i2, list, z);
    }
}

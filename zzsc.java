package com.google.android.gms.internal.consent_sdk;

import defpackage.lhc;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzsc {
    public static final /* synthetic */ int zza = 0;
    private static final zzsp zzb;

    static {
        int i2 = zzpc.zza;
        zzb = new zzsr();
    }

    public static void zzA(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzC(i2, list, z);
    }

    public static void zzB(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzE(i2, list, z);
    }

    public static void zzC(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzI(i2, list, z);
    }

    public static void zzD(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzK(i2, list, z);
    }

    public static boolean zzE(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Deprecated
    public static int zza(int i2, zzrq zzrqVar, zzsa zzsaVar) {
        int iZzC = zzpv.zzC(i2 << 3);
        return ((zzpa) zzrqVar).zzj(zzsaVar) + iZzC + iZzC;
    }

    public static int zzb(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iZzD = 0;
            while (i2 < size) {
                iZzD += zzpv.zzD(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzD;
        }
        zzqn zzqnVar = (zzqn) list;
        int iZzD2 = 0;
        while (i2 < size) {
            iZzD2 += zzpv.zzD(zzqnVar.zze(i2));
            i2++;
        }
        return iZzD2;
    }

    public static int zzc(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzpv.zzC(i2 << 3) + 4) * size;
    }

    public static int zzd(List list) {
        return list.size() * 4;
    }

    public static int zze(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzpv.zzC(i2 << 3) + 8) * size;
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
        if (!(list instanceof zzqn)) {
            int iZzD = 0;
            while (i2 < size) {
                iZzD += zzpv.zzD(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzD;
        }
        zzqn zzqnVar = (zzqn) list;
        int iZzD2 = 0;
        while (i2 < size) {
            iZzD2 += zzpv.zzD(zzqnVar.zze(i2));
            i2++;
        }
        return iZzD2;
    }

    public static int zzh(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iZzD = 0;
            while (i2 < size) {
                iZzD += zzpv.zzD(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzD;
        }
        zzre zzreVar = (zzre) list;
        int iZzD2 = 0;
        while (i2 < size) {
            iZzD2 += zzpv.zzD(zzreVar.zze(i2));
            i2++;
        }
        return iZzD2;
    }

    public static int zzi(int i2, Object obj, zzsa zzsaVar) {
        int i3 = i2 << 3;
        if (obj instanceof zzra) {
            int iZzC = zzpv.zzC(i3);
            int iZza = ((zzra) obj).zza();
            return lhc.a(iZza, iZza, iZzC);
        }
        int iZzC2 = zzpv.zzC(i3);
        int iZzj = ((zzpa) obj).zzj(zzsaVar);
        return lhc.a(iZzj, iZzj, iZzC2);
    }

    public static int zzj(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iZzC = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iZzC += zzpv.zzC((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return iZzC;
        }
        zzqn zzqnVar = (zzqn) list;
        int iZzC2 = 0;
        while (i2 < size) {
            int iZze = zzqnVar.zze(i2);
            iZzC2 += zzpv.zzC((iZze >> 31) ^ (iZze + iZze));
            i2++;
        }
        return iZzC2;
    }

    public static int zzk(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iZzD = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iZzD += zzpv.zzD((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return iZzD;
        }
        zzre zzreVar = (zzre) list;
        int iZzD2 = 0;
        while (i2 < size) {
            long jZze = zzreVar.zze(i2);
            iZzD2 += zzpv.zzD((jZze >> 63) ^ (jZze + jZze));
            i2++;
        }
        return iZzD2;
    }

    public static int zzl(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iZzC = 0;
            while (i2 < size) {
                iZzC += zzpv.zzC(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzC;
        }
        zzqn zzqnVar = (zzqn) list;
        int iZzC2 = 0;
        while (i2 < size) {
            iZzC2 += zzpv.zzC(zzqnVar.zze(i2));
            i2++;
        }
        return iZzC2;
    }

    public static int zzm(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iZzD = 0;
            while (i2 < size) {
                iZzD += zzpv.zzD(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzD;
        }
        zzre zzreVar = (zzre) list;
        int iZzD2 = 0;
        while (i2 < size) {
            iZzD2 += zzpv.zzD(zzreVar.zze(i2));
            i2++;
        }
        return iZzD2;
    }

    public static zzsp zzn() {
        return zzb;
    }

    public static void zzo(zzqb zzqbVar, Object obj, Object obj2) {
        if (((zzqk) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzp(zzsp zzspVar, Object obj, Object obj2) {
        zzqm zzqmVar = (zzqm) obj;
        zzsq zzsqVarZze = zzqmVar.zzc;
        zzsq zzsqVar = ((zzqm) obj2).zzc;
        if (!zzsq.zzc().equals(zzsqVar)) {
            if (zzsq.zzc().equals(zzsqVarZze)) {
                zzsqVarZze = zzsq.zze(zzsqVarZze, zzsqVar);
            } else {
                zzsqVarZze.zzd(zzsqVar);
            }
        }
        zzqmVar.zzc = zzsqVarZze;
    }

    public static void zzq(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzc(i2, list, z);
    }

    public static void zzr(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzg(i2, list, z);
    }

    public static void zzs(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzi(i2, list, z);
    }

    public static void zzt(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzk(i2, list, z);
    }

    public static void zzu(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzm(i2, list, z);
    }

    public static void zzv(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzo(i2, list, z);
    }

    public static void zzw(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzr(i2, list, z);
    }

    public static void zzx(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzt(i2, list, z);
    }

    public static void zzy(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzy(i2, list, z);
    }

    public static void zzz(int i2, List list, zztb zztbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.zzA(i2, list, z);
    }
}

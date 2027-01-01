package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzmg {
    private static final zzmu<?, ?> zza = new zzmw();

    public static <UT, UB> UB zza(Object obj, int i2, List<Integer> list, zzkl zzklVar, UB ub, zzmu<UT, UB> zzmuVar) {
        if (zzklVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!zzklVar.zza(iIntValue)) {
                    ub = (UB) zza(obj, i2, iIntValue, ub, zzmuVar);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = list.get(i4);
            int iIntValue2 = num.intValue();
            if (zzklVar.zza(iIntValue2)) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                ub = (UB) zza(obj, i2, iIntValue2, ub, zzmuVar);
            }
        }
        if (i3 != size) {
            list.subList(i3, size).clear();
        }
        return ub;
    }

    public static int zzb(int i2, List<?> list) {
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzf = zzjn.zzf(i2) * size;
        if (!(list instanceof zzkx)) {
            while (i3 < size) {
                Object obj = list.get(i3);
                iZzf = (obj instanceof zziy ? zzjn.zza((zziy) obj) : zzjn.zza((String) obj)) + iZzf;
                i3++;
            }
            return iZzf;
        }
        zzkx zzkxVar = (zzkx) list;
        while (i3 < size) {
            Object objZza = zzkxVar.zza(i3);
            iZzf = (objZza instanceof zziy ? zzjn.zza((zziy) objZza) : zzjn.zza((String) objZza)) + iZzf;
            i3++;
        }
        return iZzf;
    }

    public static int zzc(int i2, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjn.zzb(i2, 0) * size;
    }

    public static int zzd(int i2, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjn.zza(i2, 0L) * size;
    }

    public static int zze(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzkh)) {
            int iZzc = 0;
            while (i2 < size) {
                iZzc += zzjn.zzc(list.get(i2).intValue());
                i2++;
            }
            return iZzc;
        }
        zzkh zzkhVar = (zzkh) list;
        int iZzc2 = 0;
        while (i2 < size) {
            iZzc2 += zzjn.zzc(zzkhVar.zzb(i2));
            i2++;
        }
        return iZzc2;
    }

    public static int zzf(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlb)) {
            int iZzb = 0;
            while (i2 < size) {
                iZzb += zzjn.zzb(list.get(i2).longValue());
                i2++;
            }
            return iZzb;
        }
        zzlb zzlbVar = (zzlb) list;
        int iZzb2 = 0;
        while (i2 < size) {
            iZzb2 += zzjn.zzb(zzlbVar.zzb(i2));
            i2++;
        }
        return iZzb2;
    }

    public static int zzg(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzkh)) {
            int iZze = 0;
            while (i2 < size) {
                iZze += zzjn.zze(list.get(i2).intValue());
                i2++;
            }
            return iZze;
        }
        zzkh zzkhVar = (zzkh) list;
        int iZze2 = 0;
        while (i2 < size) {
            iZze2 += zzjn.zze(zzkhVar.zzb(i2));
            i2++;
        }
        return iZze2;
    }

    public static int zzh(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlb)) {
            int iZzd = 0;
            while (i2 < size) {
                iZzd += zzjn.zzd(list.get(i2).longValue());
                i2++;
            }
            return iZzd;
        }
        zzlb zzlbVar = (zzlb) list;
        int iZzd2 = 0;
        while (i2 < size) {
            iZzd2 += zzjn.zzd(zzlbVar.zzb(i2));
            i2++;
        }
        return iZzd2;
    }

    public static int zzi(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzkh)) {
            int iZzg = 0;
            while (i2 < size) {
                iZzg += zzjn.zzg(list.get(i2).intValue());
                i2++;
            }
            return iZzg;
        }
        zzkh zzkhVar = (zzkh) list;
        int iZzg2 = 0;
        while (i2 < size) {
            iZzg2 += zzjn.zzg(zzkhVar.zzb(i2));
            i2++;
        }
        return iZzg2;
    }

    public static int zzj(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlb)) {
            int iZze = 0;
            while (i2 < size) {
                iZze += zzjn.zze(list.get(i2).longValue());
                i2++;
            }
            return iZze;
        }
        zzlb zzlbVar = (zzlb) list;
        int iZze2 = 0;
        while (i2 < size) {
            iZze2 += zzjn.zze(zzlbVar.zzb(i2));
            i2++;
        }
        return iZze2;
    }

    public static void zzk(int i2, List<Integer> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzk(i2, list, z);
    }

    public static void zzl(int i2, List<Long> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzl(i2, list, z);
    }

    public static void zzm(int i2, List<Integer> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzm(i2, list, z);
    }

    public static void zzn(int i2, List<Long> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzn(i2, list, z);
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static void zzc(int i2, List<Integer> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzc(i2, list, z);
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static void zzd(int i2, List<Integer> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzd(i2, list, z);
    }

    public static int zze(int i2, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjn.zzf(i2) * size) + zze(list);
    }

    public static int zzf(int i2, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzjn.zzf(i2) * list.size()) + zzf(list);
    }

    public static int zzg(int i2, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjn.zzf(i2) * size) + zzg(list);
    }

    public static int zzh(int i2, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjn.zzf(i2) * size) + zzh(list);
    }

    public static int zzi(int i2, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjn.zzf(i2) * size) + zzi(list);
    }

    public static int zzj(int i2, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjn.zzf(i2) * size) + zzj(list);
    }

    public static void zze(int i2, List<Long> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zze(i2, list, z);
    }

    public static void zzf(int i2, List<Float> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzf(i2, list, z);
    }

    public static void zzg(int i2, List<Integer> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzg(i2, list, z);
    }

    public static void zzh(int i2, List<Long> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzh(i2, list, z);
    }

    public static void zzi(int i2, List<Integer> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzi(i2, list, z);
    }

    public static void zzj(int i2, List<Long> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzj(i2, list, z);
    }

    public static int zzb(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzkh)) {
            int iZza = 0;
            while (i2 < size) {
                iZza += zzjn.zza(list.get(i2).intValue());
                i2++;
            }
            return iZza;
        }
        zzkh zzkhVar = (zzkh) list;
        int iZza2 = 0;
        while (i2 < size) {
            iZza2 += zzjn.zza(zzkhVar.zzb(i2));
            i2++;
        }
        return iZza2;
    }

    public static int zzb(int i2, List<?> list, zzme<?> zzmeVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzf = zzjn.zzf(i2) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj instanceof zzku) {
                iZza = zzjn.zza((zzku) obj);
            } else {
                iZza = zzjn.zza((zzlm) obj, zzmeVar);
            }
            iZzf = iZza + iZzf;
        }
        return iZzf;
    }

    public static int zzb(int i2, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjn.zzf(i2) * size) + zzb(list);
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zza(int i2, List<zziy> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzf = zzjn.zzf(i2) * size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzf += zzjn.zza(list.get(i3));
        }
        return iZzf;
    }

    public static void zzb(int i2, List<Double> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i2, list, z);
    }

    public static void zzb(int i2, List<?> list, zznl zznlVar, zzme<?> zzmeVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i2, list, (zzme) zzmeVar);
    }

    public static int zza(int i2, List<zzlm> list, zzme<?> zzmeVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZza = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iZza += zzjn.zza(i2, list.get(i3), zzmeVar);
        }
        return iZza;
    }

    public static void zzb(int i2, List<String> list, zznl zznlVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i2, list);
    }

    public static int zza(int i2, Object obj, zzme<?> zzmeVar) {
        if (obj instanceof zzku) {
            return zzjn.zzb(i2, (zzku) obj);
        }
        return zzjn.zzb(i2, (zzlm) obj, zzmeVar);
    }

    public static zzmu<?, ?> zza() {
        return zza;
    }

    public static int zza(int i2, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjn.zza(i2, true) * size;
    }

    public static <UT, UB> UB zza(Object obj, int i2, int i3, UB ub, zzmu<UT, UB> zzmuVar) {
        if (ub == null) {
            ub = zzmuVar.zzc(obj);
        }
        zzmuVar.zzb(ub, i2, i3);
        return ub;
    }

    public static <T, FT extends zzjy<FT>> void zza(zzjv<FT> zzjvVar, T t, T t2) {
        zzjw<T> zzjwVarZza = zzjvVar.zza(t2);
        if (zzjwVarZza.zza.isEmpty()) {
            return;
        }
        zzjvVar.zzb(t).zza((zzjw) zzjwVarZza);
    }

    public static <T> void zza(zzlj zzljVar, T t, T t2, long j) {
        zzmz.zza(t, j, zzljVar.zza(zzmz.zze(t, j), zzmz.zze(t2, j)));
    }

    public static <T, UT, UB> void zza(zzmu<UT, UB> zzmuVar, T t, T t2) {
        zzmuVar.zzc(t, zzmuVar.zza(zzmuVar.zzd(t), zzmuVar.zzd(t2)));
    }

    public static void zza(Class<?> cls) {
        zzkg.class.isAssignableFrom(cls);
    }

    public static void zza(int i2, List<Boolean> list, zznl zznlVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i2, list, z);
    }

    public static void zza(int i2, List<zziy> list, zznl zznlVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i2, list);
    }

    public static void zza(int i2, List<?> list, zznl zznlVar, zzme<?> zzmeVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i2, list, (zzme) zzmeVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}

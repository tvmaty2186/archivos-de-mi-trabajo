package com.google.android.gms.internal.pal;

import defpackage.k5c;
import defpackage.zg0;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaet {
    private static final Class zza;
    private static final zzafi zzb;
    private static final zzafi zzc;
    private static final zzafi zzd;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zza = cls;
        zzb = zzab(false);
        zzc = zzab(true);
        zzd = new zzafk();
    }

    public static zzafi zzA() {
        return zzc;
    }

    public static zzafi zzB() {
        return zzd;
    }

    public static Object zzC(int i2, List list, zzadd zzaddVar, Object obj, zzafi zzafiVar) {
        if (zzaddVar == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzaddVar.zza(iIntValue)) {
                    obj = zzD(i2, iIntValue, obj, zzafiVar);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) list.get(i4);
            int iIntValue2 = num.intValue();
            if (zzaddVar.zza(iIntValue2)) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                obj = zzD(i2, iIntValue2, obj, zzafiVar);
            }
        }
        if (i3 == size) {
            return obj;
        }
        list.subList(i3, size).clear();
        return obj;
    }

    public static Object zzD(int i2, int i3, Object obj, zzafi zzafiVar) {
        if (obj == null) {
            obj = zzafiVar.zzf();
        }
        zzafiVar.zzl(obj, i2, i3);
        return obj;
    }

    public static void zzE(zzacn zzacnVar, Object obj, Object obj2) {
        zzacnVar.zza(obj2);
        throw null;
    }

    public static void zzF(zzafi zzafiVar, Object obj, Object obj2) {
        zzafiVar.zzo(obj, zzafiVar.zze(zzafiVar.zzd(obj), zzafiVar.zzd(obj2)));
    }

    public static void zzG(Class cls) {
        Class cls2;
        if (zzacz.class.isAssignableFrom(cls) || (cls2 = zza) == null || cls2.isAssignableFrom(cls)) {
            return;
        }
        zg0.p("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public static void zzH(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzc(i2, list, z);
    }

    public static void zzI(int i2, List list, zzaga zzagaVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zze(i2, list);
    }

    public static void zzJ(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzg(i2, list, z);
    }

    public static void zzK(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzj(i2, list, z);
    }

    public static void zzL(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzl(i2, list, z);
    }

    public static void zzM(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzn(i2, list, z);
    }

    public static void zzN(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzp(i2, list, z);
    }

    public static void zzO(int i2, List list, zzaga zzagaVar, zzaer zzaerVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((zzaci) zzagaVar).zzq(i2, list.get(i3), zzaerVar);
        }
    }

    public static void zzP(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzs(i2, list, z);
    }

    public static void zzQ(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzu(i2, list, z);
    }

    public static void zzR(int i2, List list, zzaga zzagaVar, zzaer zzaerVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((zzaci) zzagaVar).zzv(i2, list.get(i3), zzaerVar);
        }
    }

    public static void zzS(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzx(i2, list, z);
    }

    public static void zzT(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzz(i2, list, z);
    }

    public static void zzU(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzB(i2, list, z);
    }

    public static void zzV(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzD(i2, list, z);
    }

    public static void zzW(int i2, List list, zzaga zzagaVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzG(i2, list);
    }

    public static void zzX(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzI(i2, list, z);
    }

    public static void zzY(int i2, List list, zzaga zzagaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagaVar.zzK(i2, list, z);
    }

    public static boolean zzZ(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int zza(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzA(i2 << 3) + 1) * size;
    }

    public static void zzaa(zzaea zzaeaVar, Object obj, Object obj2, long j) {
        zzafs.zzs(obj, j, zzaea.zzc(zzafs.zzf(obj, j), zzafs.zzf(obj2, j)));
    }

    private static zzafi zzab(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzafi) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static int zzb(List list) {
        return list.size();
    }

    public static int zzc(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzz = zzach.zzz(i2) * size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzz += zzach.zzt((zzaby) list.get(i3));
        }
        return iZzz;
    }

    public static int zzd(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzz(i2) * size) + zze(list);
    }

    public static int zze(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzada)) {
            int iZzv = 0;
            while (i2 < size) {
                iZzv += zzach.zzv(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzv;
        }
        zzada zzadaVar = (zzada) list;
        int iZzv2 = 0;
        while (i2 < size) {
            iZzv2 += zzach.zzv(zzadaVar.zze(i2));
            i2++;
        }
        return iZzv2;
    }

    public static int zzf(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzA(i2 << 3) + 4) * size;
    }

    public static int zzg(List list) {
        return list.size() * 4;
    }

    public static int zzh(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzA(i2 << 3) + 8) * size;
    }

    public static int zzi(List list) {
        return list.size() * 8;
    }

    public static int zzj(int i2, List list, zzaer zzaerVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzu = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iZzu += zzach.zzu(i2, (zzaef) list.get(i3), zzaerVar);
        }
        return iZzu;
    }

    public static int zzk(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzz(i2) * size) + zzl(list);
    }

    public static int zzl(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzada)) {
            int iZzv = 0;
            while (i2 < size) {
                iZzv += zzach.zzv(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzv;
        }
        zzada zzadaVar = (zzada) list;
        int iZzv2 = 0;
        while (i2 < size) {
            iZzv2 += zzach.zzv(zzadaVar.zze(i2));
            i2++;
        }
        return iZzv2;
    }

    public static int zzm(int i2, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzach.zzz(i2) * list.size()) + zzn(list);
    }

    public static int zzn(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzadu)) {
            int iZzB = 0;
            while (i2 < size) {
                iZzB += zzach.zzB(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzB;
        }
        zzadu zzaduVar = (zzadu) list;
        int iZzB2 = 0;
        while (i2 < size) {
            iZzB2 += zzach.zzB(zzaduVar.zze(i2));
            i2++;
        }
        return iZzB2;
    }

    public static int zzo(int i2, Object obj, zzaer zzaerVar) {
        if (!(obj instanceof zzadl)) {
            return zzach.zzx((zzaef) obj, zzaerVar) + zzach.zzA(i2 << 3);
        }
        int iZzA = zzach.zzA(i2 << 3);
        int iZza = ((zzadl) obj).zza();
        return k5c.A(iZza, iZza, iZzA);
    }

    public static int zzp(int i2, List list, zzaer zzaerVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzz = zzach.zzz(i2) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            iZzz = (obj instanceof zzadl ? zzach.zzw((zzadl) obj) : zzach.zzx((zzaef) obj, zzaerVar)) + iZzz;
        }
        return iZzz;
    }

    public static int zzq(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzz(i2) * size) + zzr(list);
    }

    public static int zzr(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzada)) {
            int iZzA = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iZzA += zzach.zzA((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return iZzA;
        }
        zzada zzadaVar = (zzada) list;
        int iZzA2 = 0;
        while (i2 < size) {
            int iZze = zzadaVar.zze(i2);
            iZzA2 += zzach.zzA((iZze >> 31) ^ (iZze + iZze));
            i2++;
        }
        return iZzA2;
    }

    public static int zzs(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzz(i2) * size) + zzt(list);
    }

    public static int zzt(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzadu)) {
            int iZzB = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iZzB += zzach.zzB((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return iZzB;
        }
        zzadu zzaduVar = (zzadu) list;
        int iZzB2 = 0;
        while (i2 < size) {
            long jZze = zzaduVar.zze(i2);
            iZzB2 += zzach.zzB((jZze >> 63) ^ (jZze + jZze));
            i2++;
        }
        return iZzB2;
    }

    public static int zzu(int i2, List list) {
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzz = zzach.zzz(i2) * size;
        if (!(list instanceof zzadn)) {
            while (i3 < size) {
                Object obj = list.get(i3);
                iZzz = (obj instanceof zzaby ? zzach.zzt((zzaby) obj) : zzach.zzy((String) obj)) + iZzz;
                i3++;
            }
            return iZzz;
        }
        zzadn zzadnVar = (zzadn) list;
        while (i3 < size) {
            Object objZzf = zzadnVar.zzf(i3);
            iZzz = (objZzf instanceof zzaby ? zzach.zzt((zzaby) objZzf) : zzach.zzy((String) objZzf)) + iZzz;
            i3++;
        }
        return iZzz;
    }

    public static int zzv(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzz(i2) * size) + zzw(list);
    }

    public static int zzw(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzada)) {
            int iZzA = 0;
            while (i2 < size) {
                iZzA += zzach.zzA(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzA;
        }
        zzada zzadaVar = (zzada) list;
        int iZzA2 = 0;
        while (i2 < size) {
            iZzA2 += zzach.zzA(zzadaVar.zze(i2));
            i2++;
        }
        return iZzA2;
    }

    public static int zzx(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzach.zzz(i2) * size) + zzy(list);
    }

    public static int zzy(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzadu)) {
            int iZzB = 0;
            while (i2 < size) {
                iZzB += zzach.zzB(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzB;
        }
        zzadu zzaduVar = (zzadu) list;
        int iZzB2 = 0;
        while (i2 < size) {
            iZzB2 += zzach.zzB(zzaduVar.zze(i2));
            i2++;
        }
        return iZzB2;
    }

    public static zzafi zzz() {
        return zzb;
    }
}

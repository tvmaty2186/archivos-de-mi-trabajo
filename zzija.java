package com.google.android.gms.internal.ads;

import defpackage.yz0;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzija {
    public static final /* synthetic */ int zza = 0;
    private static final zzijk zzb = new zzijm();

    public static int zzA(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((yz0.a(i2 << 3, 9, 352) >>> 6) + 8) * size;
    }

    @Deprecated
    public static int zzB(int i2, zziii zziiiVar, zziiz zziizVar) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i2 << 3) * 9)) >>> 6;
        return iNumberOfLeadingZeros + iNumberOfLeadingZeros + ((zzifg) zziiiVar).zzaT(zziizVar);
    }

    public static zzijk zzC() {
        return zzb;
    }

    public static boolean zzD(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzE(zzign zzignVar, Object obj, Object obj2) {
        if (((zzigy) obj2).zza.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzF(zzijk zzijkVar, Object obj, Object obj2) {
        zzihc zzihcVar = (zzihc) obj;
        zzijl zzijlVarZzc = zzihcVar.zzt;
        zzijl zzijlVar = ((zzihc) obj2).zzt;
        if (!zzijl.zza().equals(zzijlVar)) {
            if (zzijl.zza().equals(zzijlVarZzc)) {
                zzijlVarZzc = zzijl.zzc(zzijlVarZzc, zzijlVar);
            } else {
                zzijlVarZzc.zzm(zzijlVar);
            }
        }
        zzihcVar.zzt = zzijlVarZzc;
    }

    public static Object zzG(Object obj, int i2, List list, zzihi zzihiVar, Object obj2, zzijk zzijkVar) {
        if (zzihiVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzihiVar.zza(iIntValue)) {
                    obj2 = zzH(obj, i2, iIntValue, obj2, zzijkVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) list.get(i4);
            int iIntValue2 = num.intValue();
            if (zzihiVar.zza(iIntValue2)) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                obj2 = zzH(obj, i2, iIntValue2, obj2, zzijkVar);
            }
        }
        if (i3 != size) {
            list.subList(i3, size).clear();
        }
        return obj2;
    }

    public static Object zzH(Object obj, int i2, int i3, Object obj2, zzijk zzijkVar) {
        if (obj2 == null) {
            obj2 = zzijm.zzj(obj);
        }
        zzijm.zzi((zzijl) obj2, i2, i3);
        return obj2;
    }

    public static void zza(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzC(i2, list, z);
    }

    public static void zzb(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzB(i2, list, z);
    }

    public static void zzc(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzy(i2, list, z);
    }

    public static void zzd(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzz(i2, list, z);
    }

    public static void zze(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzL(i2, list, z);
    }

    public static void zzf(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzA(i2, list, z);
    }

    public static void zzg(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzJ(i2, list, z);
    }

    public static void zzh(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzw(i2, list, z);
    }

    public static void zzi(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzH(i2, list, z);
    }

    public static void zzj(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzK(i2, list, z);
    }

    public static void zzk(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzx(i2, list, z);
    }

    public static void zzl(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzI(i2, list, z);
    }

    public static void zzm(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzD(i2, list, z);
    }

    public static void zzn(int i2, List list, zzigi zzigiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzE(i2, list, z);
    }

    public static void zzo(int i2, List list, zzigi zzigiVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzF(i2, list);
    }

    public static void zzp(int i2, List list, zzigi zzigiVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzigiVar.zzG(i2, list);
    }

    public static void zzq(int i2, List list, zzigi zzigiVar, zziiz zziizVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzigiVar.zzr(i2, list.get(i3), zziizVar);
        }
    }

    public static void zzr(int i2, List list, zzigi zzigiVar, zziiz zziizVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzigiVar.zzs(i2, list.get(i3), zziizVar);
        }
    }

    public static int zzs(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zziia)) {
            int iNumberOfLeadingZeros = 0;
            while (i2 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i2)).longValue()) * 9)) >>> 6;
                i2++;
            }
            return iNumberOfLeadingZeros;
        }
        zziia zziiaVar = (zziia) list;
        int iB = 0;
        while (i2 < size) {
            iB += yz0.b(9, 640, zziiaVar.zzc(i2)) >>> 6;
            i2++;
        }
        return iB;
    }

    public static int zzt(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zziia)) {
            int iNumberOfLeadingZeros = 0;
            while (i2 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i2)).longValue()) * 9)) >>> 6;
                i2++;
            }
            return iNumberOfLeadingZeros;
        }
        zziia zziiaVar = (zziia) list;
        int iB = 0;
        while (i2 < size) {
            iB += yz0.b(9, 640, zziiaVar.zzc(i2)) >>> 6;
            i2++;
        }
        return iB;
    }

    public static int zzu(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zziia)) {
            int iB = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iB += yz0.b(9, 640, (jLongValue >> 63) ^ (jLongValue + jLongValue)) >>> 6;
                i2++;
            }
            return iB;
        }
        zziia zziiaVar = (zziia) list;
        int iB2 = 0;
        while (i2 < size) {
            long jZzc = zziiaVar.zzc(i2);
            iB2 += yz0.b(9, 640, (jZzc >> 63) ^ (jZzc + jZzc)) >>> 6;
            i2++;
        }
        return iB2;
    }

    public static int zzv(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzihd)) {
            int iB = 0;
            while (i2 < size) {
                iB += yz0.b(9, 640, ((Integer) list.get(i2)).intValue()) >>> 6;
                i2++;
            }
            return iB;
        }
        zzihd zzihdVar = (zzihd) list;
        int iB2 = 0;
        while (i2 < size) {
            iB2 += yz0.b(9, 640, zzihdVar.zzf(i2)) >>> 6;
            i2++;
        }
        return iB2;
    }

    public static int zzw(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzihd)) {
            int iB = 0;
            while (i2 < size) {
                iB += yz0.b(9, 640, ((Integer) list.get(i2)).intValue()) >>> 6;
                i2++;
            }
            return iB;
        }
        zzihd zzihdVar = (zzihd) list;
        int iB2 = 0;
        while (i2 < size) {
            iB2 += yz0.b(9, 640, zzihdVar.zzf(i2)) >>> 6;
            i2++;
        }
        return iB2;
    }

    public static int zzx(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzihd)) {
            int iNumberOfLeadingZeros = 0;
            while (i2 < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i2)).intValue()) * 9)) >>> 6;
                i2++;
            }
            return iNumberOfLeadingZeros;
        }
        zzihd zzihdVar = (zzihd) list;
        int iA = 0;
        while (i2 < size) {
            iA += yz0.a(zzihdVar.zzf(i2), 9, 352) >>> 6;
            i2++;
        }
        return iA;
    }

    public static int zzy(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzihd)) {
            int iA = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iA += yz0.a((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352) >>> 6;
                i2++;
            }
            return iA;
        }
        zzihd zzihdVar = (zzihd) list;
        int iA2 = 0;
        while (i2 < size) {
            int iZzf = zzihdVar.zzf(i2);
            iA2 += yz0.a((iZzf >> 31) ^ (iZzf + iZzf), 9, 352) >>> 6;
            i2++;
        }
        return iA2;
    }

    public static int zzz(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((yz0.a(i2 << 3, 9, 352) >>> 6) + 4) * size;
    }
}

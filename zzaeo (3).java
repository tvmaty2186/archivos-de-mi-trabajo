package com.google.ads.interactivemedia.v3.internal;

import defpackage.k5c;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaeo {
    public static final /* synthetic */ int zza = 0;
    private static final zzaex zzb;

    static {
        int i2 = zzabi.zza;
        zzb = new zzaez();
    }

    @Deprecated
    public static int zzA(int i2, zzadx zzadxVar, zzaem zzaemVar) {
        int iZzv = zzabz.zzv(i2 << 3);
        return ((zzabg) zzadxVar).zzar(zzaemVar) + iZzv + iZzv;
    }

    public static zzaex zzB() {
        return zzb;
    }

    public static boolean zzC(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzD(zzacf zzacfVar, Object obj, Object obj2) {
        if (((zzacp) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzE(zzaex zzaexVar, Object obj, Object obj2) {
        zzacs zzacsVar = (zzacs) obj;
        zzaey zzaeyVarZzc = zzacsVar.zzc;
        zzaey zzaeyVar = ((zzacs) obj2).zzc;
        if (!zzaey.zza().equals(zzaeyVar)) {
            if (zzaey.zza().equals(zzaeyVarZzc)) {
                zzaeyVarZzc = zzaey.zzc(zzaeyVarZzc, zzaeyVar);
            } else {
                zzaeyVarZzc.zzl(zzaeyVar);
            }
        }
        zzacsVar.zzc = zzaeyVarZzc;
    }

    public static Object zzF(Object obj, int i2, List list, zzacw zzacwVar, Object obj2, zzaex zzaexVar) {
        if (zzacwVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzacwVar.zza(iIntValue)) {
                    obj2 = zzG(obj, i2, iIntValue, obj2, zzaexVar);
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
            if (zzacwVar.zza(iIntValue2)) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                obj2 = zzG(obj, i2, iIntValue2, obj2, zzaexVar);
            }
        }
        if (i3 != size) {
            list.subList(i3, size).clear();
        }
        return obj2;
    }

    public static Object zzG(Object obj, int i2, int i3, Object obj2, zzaex zzaexVar) {
        if (obj2 == null) {
            obj2 = zzaexVar.zzh(obj);
        }
        zzaexVar.zza(obj2, i2, i3);
        return obj2;
    }

    public static void zza(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzC(i2, list, z);
    }

    public static void zzb(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzB(i2, list, z);
    }

    public static void zzc(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzy(i2, list, z);
    }

    public static void zzd(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzz(i2, list, z);
    }

    public static void zze(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzL(i2, list, z);
    }

    public static void zzf(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzA(i2, list, z);
    }

    public static void zzg(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzJ(i2, list, z);
    }

    public static void zzh(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzw(i2, list, z);
    }

    public static void zzi(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzH(i2, list, z);
    }

    public static void zzj(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzK(i2, list, z);
    }

    public static void zzk(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzx(i2, list, z);
    }

    public static void zzl(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzI(i2, list, z);
    }

    public static void zzm(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzD(i2, list, z);
    }

    public static void zzn(int i2, List list, zzafk zzafkVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzafkVar.zzE(i2, list, z);
    }

    public static int zzo(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzadm)) {
            int iZzw = 0;
            while (i2 < size) {
                iZzw += zzabz.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzw;
        }
        zzadm zzadmVar = (zzadm) list;
        int iZzw2 = 0;
        while (i2 < size) {
            iZzw2 += zzabz.zzw(zzadmVar.zzd(i2));
            i2++;
        }
        return iZzw2;
    }

    public static int zzp(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzadm)) {
            int iZzw = 0;
            while (i2 < size) {
                iZzw += zzabz.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iZzw;
        }
        zzadm zzadmVar = (zzadm) list;
        int iZzw2 = 0;
        while (i2 < size) {
            iZzw2 += zzabz.zzw(zzadmVar.zzd(i2));
            i2++;
        }
        return iZzw2;
    }

    public static int zzq(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzadm)) {
            int iZzw = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iZzw += zzabz.zzw((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return iZzw;
        }
        zzadm zzadmVar = (zzadm) list;
        int iZzw2 = 0;
        while (i2 < size) {
            long jZzd = zzadmVar.zzd(i2);
            iZzw2 += zzabz.zzw((jZzd >> 63) ^ (jZzd + jZzd));
            i2++;
        }
        return iZzw2;
    }

    public static int zzr(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzact)) {
            int iZzw = 0;
            while (i2 < size) {
                iZzw += zzabz.zzw(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzw;
        }
        zzact zzactVar = (zzact) list;
        int iZzw2 = 0;
        while (i2 < size) {
            iZzw2 += zzabz.zzw(zzactVar.zzf(i2));
            i2++;
        }
        return iZzw2;
    }

    public static int zzs(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzact)) {
            int iZzw = 0;
            while (i2 < size) {
                iZzw += zzabz.zzw(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzw;
        }
        zzact zzactVar = (zzact) list;
        int iZzw2 = 0;
        while (i2 < size) {
            iZzw2 += zzabz.zzw(zzactVar.zzf(i2));
            i2++;
        }
        return iZzw2;
    }

    public static int zzt(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzact)) {
            int iZzv = 0;
            while (i2 < size) {
                iZzv += zzabz.zzv(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iZzv;
        }
        zzact zzactVar = (zzact) list;
        int iZzv2 = 0;
        while (i2 < size) {
            iZzv2 += zzabz.zzv(zzactVar.zzf(i2));
            i2++;
        }
        return iZzv2;
    }

    public static int zzu(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzact)) {
            int iZzv = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iZzv += zzabz.zzv((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return iZzv;
        }
        zzact zzactVar = (zzact) list;
        int iZzv2 = 0;
        while (i2 < size) {
            int iZzf = zzactVar.zzf(i2);
            iZzv2 += zzabz.zzv((iZzf >> 31) ^ (iZzf + iZzf));
            i2++;
        }
        return iZzv2;
    }

    public static int zzv(List list) {
        return list.size() * 4;
    }

    public static int zzw(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzabz.zzv(i2 << 3) + 4) * size;
    }

    public static int zzx(List list) {
        return list.size() * 8;
    }

    public static int zzy(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzabz.zzv(i2 << 3) + 8) * size;
    }

    public static int zzz(int i2, Object obj, zzaem zzaemVar) {
        int i3 = i2 << 3;
        if (obj instanceof zzadi) {
            int iZzv = zzabz.zzv(i3);
            int iZzb = ((zzadi) obj).zzb();
            return k5c.a(iZzb, iZzb, iZzv);
        }
        int iZzv2 = zzabz.zzv(i3);
        int iZzar = ((zzabg) obj).zzar(zzaemVar);
        return k5c.a(iZzar, iZzar, iZzv2);
    }
}

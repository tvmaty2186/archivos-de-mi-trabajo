package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgzp {
    public static boolean zza(Iterable iterable, zzgwa zzgwaVar) {
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            zzgwaVar.getClass();
            return zzc((List) iterable, zzgwaVar);
        }
        Iterator it = iterable.iterator();
        zzgwaVar.getClass();
        boolean z = false;
        while (it.hasNext()) {
            if (zzgwaVar.zza(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static Object zzb(Iterable iterable, Object obj) {
        zzhbp it = ((zzhbg) iterable).iterator();
        return it.hasNext() ? it.next() : obj;
    }

    private static boolean zzc(List list, zzgwa zzgwaVar) {
        int i2 = 0;
        int i3 = 0;
        while (i2 < list.size()) {
            Object obj = list.get(i2);
            if (!zzgwaVar.zza(obj)) {
                if (i2 > i3) {
                    try {
                        list.set(i3, obj);
                    } catch (IllegalArgumentException unused) {
                        zzd(list, zzgwaVar, i3, i2);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        zzd(list, zzgwaVar, i3, i2);
                        return true;
                    }
                }
                i3++;
            }
            i2++;
        }
        list.subList(i3, list.size()).clear();
        return i2 != i3;
    }

    private static void zzd(List list, zzgwa zzgwaVar, int i2, int i3) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i3) {
                break;
            } else if (zzgwaVar.zza(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i3--;
            if (i3 < i2) {
                return;
            } else {
                list.remove(i3);
            }
        }
    }
}

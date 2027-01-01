package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhab {
    public static ArrayList zza(Iterator it) {
        ArrayList arrayList = new ArrayList();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static ArrayList zzb(int i2) {
        zzgxx.zzb(i2, "initialArraySize");
        return new ArrayList(i2);
    }

    public static List zzc(List list, zzgvq zzgvqVar) {
        return list instanceof RandomAccess ? new zzgzy(list, zzgvqVar) : new zzhaa(list, zzgvqVar);
    }
}

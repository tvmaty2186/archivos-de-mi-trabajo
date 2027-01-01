package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bt7 {
    public final LinkedHashMap a = new LinkedHashMap();
    public long b;
    public long c;
    public long d;

    public final void a(List list, Long l) {
        LinkedHashMap linkedHashMap;
        long jLongValue;
        list.getClass();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.a;
            jLongValue = 0;
            if (!zHasNext) {
                break;
            }
            ys7 ys7Var = (ys7) it.next();
            at7 at7Var = new at7(ys7Var.a, ys7Var.b, ys7Var.d);
            Long l2 = (Long) linkedHashMap.get(at7Var);
            long jLongValue2 = (l2 != null ? l2.longValue() : 0L) - ys7Var.c;
            if (jLongValue2 < 0) {
                jLongValue2 = 0;
            }
            if (jLongValue2 == 0) {
                linkedHashMap.remove(at7Var);
            } else {
                linkedHashMap.put(at7Var, Long.valueOf(jLongValue2));
            }
        }
        if (l == null || l.longValue() < 0) {
            return;
        }
        long jMax = Math.max(this.b, l.longValue());
        this.b = jMax;
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        setEntrySet.getClass();
        for (Map.Entry entry : setEntrySet) {
            entry.getClass();
            Object key = entry.getKey();
            key.getClass();
            Object value = entry.getValue();
            value.getClass();
            jLongValue += ((Long) value).longValue() * ((long) ((at7) key).c);
        }
        this.c = jMax + jLongValue;
    }

    public final long b() {
        Collection collectionValues = this.a.values();
        collectionValues.getClass();
        return CollectionsKt.k0(collectionValues);
    }

    public final long c(int i2, long j, String str) {
        str.getClass();
        long j2 = 0;
        if (1 > i2 || i2 >= 3) {
            zg0.p("Failed requirement.");
            return 0L;
        }
        if (this.b >= j) {
            return 0L;
        }
        long j3 = j - this.c;
        LinkedHashMap linkedHashMap = this.a;
        Set setEntrySet = linkedHashMap.entrySet();
        setEntrySet.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (!((at7) ((Map.Entry) obj).getKey()).a.equals(str)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            String str2 = ((at7) ((Map.Entry) obj2).getKey()).a;
            Object arrayList2 = linkedHashMap2.get(str2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(str2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        long j4 = 0;
        for (List list : linkedHashMap2.values()) {
            Iterator it = list.iterator();
            long jLongValue = j2;
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                value.getClass();
                jLongValue = ((Number) value).longValue() + jLongValue;
            }
            Iterator it2 = list.iterator();
            long j5 = (jLongValue / 1000) * 1000;
            long jLongValue2 = j2;
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                entry.getClass();
                Object key = entry.getKey();
                key.getClass();
                Object value2 = entry.getValue();
                value2.getClass();
                Long l = (Long) value2;
                long jMin = Math.min(l.longValue(), j5);
                j5 -= jMin;
                jLongValue2 = ((l.longValue() - jMin) * ((long) ((at7) key).c)) + jLongValue2;
                it2 = it2;
                j2 = j2;
            }
            j4 += jLongValue2;
        }
        long j6 = j2;
        long j7 = j3 + j4;
        if (j7 < j6) {
            j7 = j6;
        }
        long j8 = i2;
        long j9 = ((j7 + j8) - 1) / j8;
        Set setEntrySet2 = linkedHashMap.entrySet();
        setEntrySet2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : setEntrySet2) {
            if (((at7) ((Map.Entry) obj3).getKey()).a.equals(str)) {
                arrayList3.add(obj3);
            }
        }
        int size2 = arrayList3.size();
        long jLongValue3 = j6;
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = arrayList3.get(i4);
            i4++;
            Object value3 = ((Map.Entry) obj4).getValue();
            value3.getClass();
            jLongValue3 += ((Number) value3).longValue();
        }
        long j10 = (jLongValue3 + j9) % 1000;
        return j9 + (j10 == j6 ? j6 : 1000 - j10);
    }
}

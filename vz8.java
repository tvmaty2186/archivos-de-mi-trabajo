package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vz8 {
    public final LinkedHashMap a;

    public vz8(int i2) {
        switch (i2) {
            case 1:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public void a(nk6 nk6Var) {
        nk6Var.getClass();
        int i2 = nk6Var.startVersion;
        int i3 = nk6Var.endVersion;
        Integer numValueOf = Integer.valueOf(i2);
        LinkedHashMap linkedHashMap = this.a;
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(i3))) {
            Objects.toString(treeMap2.get(Integer.valueOf(i3)));
            nk6Var.toString();
        }
        treeMap2.put(Integer.valueOf(i3), nk6Var);
    }

    public List b(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.a;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (Intrinsics.b(((tub) entry.getKey()).b(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap2.remove((tub) it.next());
        }
        return CollectionsKt.q0(linkedHashMap.values());
    }

    public mu9 c(tub tubVar) {
        LinkedHashMap linkedHashMap = this.a;
        Object mu9Var = linkedHashMap.get(tubVar);
        if (mu9Var == null) {
            mu9Var = new mu9(tubVar);
            linkedHashMap.put(tubVar, mu9Var);
        }
        return (mu9) mu9Var;
    }
}

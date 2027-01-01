package com.google.common.collect;

import defpackage.f3;
import defpackage.hya;
import defpackage.o6a;
import defpackage.qhc;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((CompactHashMap) obj).clear();
                break;
            case 1:
                ((CompactHashMap) obj).clear();
                break;
            default:
                ((f3) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean zContains;
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                CompactHashMap compactHashMap = (CompactHashMap) obj2;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iE = compactHashMap.e(entry.getKey());
                    if (iE != -1 && hya.y(CompactHashMap.access$600(compactHashMap, iE), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((CompactHashMap) obj2).containsKey(obj);
            default:
                if (obj instanceof o6a) {
                    o6a o6aVar = (o6a) obj;
                    Map map = (Map) qhc.Q(o6aVar.getRowKey(), ((f3) obj2).rowMap());
                    if (map != null) {
                        Set setEntrySet = map.entrySet();
                        ImmutableEntry immutableEntry = new ImmutableEntry(o6aVar.getColumnKey(), o6aVar.getValue());
                        setEntrySet.getClass();
                        try {
                            zContains = setEntrySet.contains(immutableEntry);
                        } catch (ClassCastException | NullPointerException unused) {
                            zContains = false;
                        }
                        if (zContains) {
                            return true;
                        }
                    }
                    break;
                }
                return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((CompactHashMap) obj).entrySetIterator();
            case 1:
                return ((CompactHashMap) obj).keySetIterator();
            default:
                return ((f3) obj).cellIterator();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iD;
        int iO;
        boolean zRemove;
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                CompactHashMap compactHashMap = (CompactHashMap) obj2;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!compactHashMap.needsAllocArrays() && (iO = qhc.O(entry.getKey(), entry.getValue(), (iD = compactHashMap.d()), CompactHashMap.access$800(compactHashMap), compactHashMap.h(), compactHashMap.i(), compactHashMap.j())) != -1) {
                        compactHashMap.moveLastEntry(iO, iD);
                        CompactHashMap.access$1210(compactHashMap);
                        compactHashMap.incrementModCount();
                        return true;
                    }
                }
                return false;
            case 1:
                CompactHashMap compactHashMap2 = (CompactHashMap) obj2;
                Map mapDelegateOrNull2 = compactHashMap2.delegateOrNull();
                if (mapDelegateOrNull2 != null) {
                    return mapDelegateOrNull2.keySet().remove(obj);
                }
                return compactHashMap2.f(obj) != CompactHashMap.g;
            default:
                if (obj instanceof o6a) {
                    o6a o6aVar = (o6a) obj;
                    Map map = (Map) qhc.Q(o6aVar.getRowKey(), ((f3) obj2).rowMap());
                    if (map != null) {
                        Set setEntrySet = map.entrySet();
                        ImmutableEntry immutableEntry = new ImmutableEntry(o6aVar.getColumnKey(), o6aVar.getValue());
                        setEntrySet.getClass();
                        try {
                            zRemove = setEntrySet.remove(immutableEntry);
                        } catch (ClassCastException | NullPointerException unused) {
                            zRemove = false;
                        }
                        if (zRemove) {
                            return true;
                        }
                    }
                    break;
                }
                return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((CompactHashMap) obj).size();
            case 1:
                return ((CompactHashMap) obj).size();
            default:
                return ((f3) obj).size();
        }
    }
}

package com.google.common.collect;

import defpackage.n66;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ MapMakerInternalMap b;

    public /* synthetic */ h1(MapMakerInternalMap mapMakerInternalMap, int i2) {
        this.a = i2;
        this.b = mapMakerInternalMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i2 = this.a;
        MapMakerInternalMap mapMakerInternalMap = this.b;
        switch (i2) {
            case 0:
                mapMakerInternalMap.clear();
                break;
            default:
                mapMakerInternalMap.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        Object obj2;
        int i2 = this.a;
        MapMakerInternalMap mapMakerInternalMap = this.b;
        switch (i2) {
            case 0:
                return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = mapMakerInternalMap.get(key)) != null && mapMakerInternalMap.valueEquivalence().equivalent(entry.getValue(), obj2);
            default:
                return mapMakerInternalMap.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        int i2 = this.a;
        MapMakerInternalMap mapMakerInternalMap = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return mapMakerInternalMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.a;
        MapMakerInternalMap mapMakerInternalMap = this.b;
        switch (i2) {
            case 0:
                return new n66(mapMakerInternalMap, 0);
            default:
                return new n66(mapMakerInternalMap, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        int i2 = this.a;
        MapMakerInternalMap mapMakerInternalMap = this.b;
        switch (i2) {
            case 0:
                return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && mapMakerInternalMap.remove(key, entry.getValue());
            default:
                return mapMakerInternalMap.remove(obj) != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i2 = this.a;
        MapMakerInternalMap mapMakerInternalMap = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return mapMakerInternalMap.size();
    }
}

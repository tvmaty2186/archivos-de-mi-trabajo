package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class n extends i implements SortedMap {
    public SortedSet f;
    public final /* synthetic */ AbstractMapBasedMultimap g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, sortedMap);
        this.g = abstractMapBasedMultimap;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return h().comparator();
    }

    @Override // defpackage.r76
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SortedSet b() {
        return new o(this.g, h());
    }

    @Override // com.google.common.collect.i, defpackage.r76, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.f = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return h().firstKey();
    }

    public SortedMap h() {
        return (SortedMap) this.d;
    }

    public SortedMap headMap(Object obj) {
        return new n(this.g, h().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return h().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new n(this.g, h().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new n(this.g, h().tailMap(obj));
    }
}

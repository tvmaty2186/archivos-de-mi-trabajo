package com.google.common.collect;

import defpackage.n66;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends AbstractCollection {
    public final /* synthetic */ int a;
    public final /* synthetic */ AbstractMap b;

    public /* synthetic */ b0(AbstractMap abstractMap, int i2) {
        this.a = i2;
        this.b = abstractMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int i2 = this.a;
        AbstractMap abstractMap = this.b;
        switch (i2) {
            case 0:
                ((CompactHashMap) abstractMap).clear();
                break;
            default:
                ((MapMakerInternalMap) abstractMap).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.a) {
            case 1:
                return ((MapMakerInternalMap) this.b).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.a) {
            case 1:
                return ((MapMakerInternalMap) this.b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.a;
        AbstractMap abstractMap = this.b;
        switch (i2) {
            case 0:
                return ((CompactHashMap) abstractMap).valuesIterator();
            default:
                return new n66((MapMakerInternalMap) abstractMap, 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i2 = this.a;
        AbstractMap abstractMap = this.b;
        switch (i2) {
            case 0:
                return ((CompactHashMap) abstractMap).size();
            default:
                return ((MapMakerInternalMap) abstractMap).size();
        }
    }
}

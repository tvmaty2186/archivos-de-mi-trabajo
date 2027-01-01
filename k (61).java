package com.google.common.collect;

import defpackage.pt5;
import defpackage.te6;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class k extends pt5 {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j2 j2Var) {
        super(j2Var);
        this.e = j2Var;
    }

    @Override // defpackage.pt5, defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.d) {
            case 0:
                te6.S(iterator());
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // defpackage.pt5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.d) {
            case 1:
                j2 j2Var = (j2) this.e;
                return j2Var.e.contains(obj, j2Var.d);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.d) {
            case 0:
                return ((Map) this.c).keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        switch (this.d) {
            case 0:
                return this == obj || ((Map) this.c).keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.d) {
            case 0:
                return ((Map) this.c).keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.pt5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.d) {
            case 0:
                return new h(this, ((Map) this.c).entrySet().iterator());
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.pt5, defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int size;
        int i2 = this.d;
        Object obj2 = this.e;
        switch (i2) {
            case 0:
                Collection collection = (Collection) ((Map) this.c).remove(obj);
                if (collection != null) {
                    size = collection.size();
                    collection.clear();
                    AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) obj2, size);
                } else {
                    size = 0;
                }
                return size > 0;
            default:
                j2 j2Var = (j2) obj2;
                return j2Var.e.remove(obj, j2Var.d) != null;
        }
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.d) {
            case 1:
                return ((j2) this.e).d(com.google.common.base.e.c(com.google.common.base.e.g(com.google.common.base.e.e(collection)), Maps$EntryFunction.KEY));
            default:
                return super.retainAll(collection);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AbstractMapBasedMultimap abstractMapBasedMultimap, Map map) {
        super(map);
        this.e = abstractMapBasedMultimap;
    }
}

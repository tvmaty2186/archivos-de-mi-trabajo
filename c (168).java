package com.google.common.collect;

import defpackage.d3;
import defpackage.jy3;
import defpackage.k76;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends jy3 {
    public final /* synthetic */ int a;
    public final Set b;
    public final /* synthetic */ AbstractBiMap c;

    public c(AbstractBiMap abstractBiMap, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.c = abstractBiMap;
                this.b = abstractBiMap.inverse.keySet();
                break;
            default:
                this.c = abstractBiMap;
                this.b = abstractBiMap.delegate.entrySet();
                break;
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.a) {
            case 0:
                this.c.clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.b.contains(new k76((Map.Entry) obj));
            default:
                return super.contains(obj);
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                return standardContainsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // defpackage.jy3, defpackage.ey3
    public final Object delegate() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.tx3, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.a;
        AbstractBiMap abstractBiMap = this.c;
        switch (i2) {
            case 0:
                return abstractBiMap.entrySetIterator();
            default:
                return new d3(abstractBiMap.entrySet().iterator(), 1);
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.a) {
            case 0:
                Set set = this.b;
                if (!set.contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                ((AbstractBiMap) this.c.inverse).delegate.remove(entry.getValue());
                set.remove(entry);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.a) {
            case 0:
                return standardRemoveAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.a) {
            case 0:
                return standardRetainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }

    @Override // defpackage.tx3, java.util.Collection
    public final Object[] toArray() {
        switch (this.a) {
            case 0:
                break;
        }
        return standardToArray();
    }

    @Override // defpackage.ey3
    public String toString() {
        switch (this.a) {
            case 1:
                return standardToString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.jy3, defpackage.tx3, defpackage.ey3
    public final Collection delegate() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.jy3, defpackage.tx3, defpackage.ey3
    public final Set delegate() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.tx3, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.a) {
            case 0:
                break;
        }
        return standardToArray(objArr);
    }
}

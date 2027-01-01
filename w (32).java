package com.google.common.collect;

import defpackage.cp;
import defpackage.gha;
import defpackage.rv;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w implements Iterator {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ Serializable e;

    public w(AbstractMapBasedMultiset abstractMapBasedMultiset) {
        this.a = 0;
        this.e = abstractMapBasedMultiset;
        this.b = abstractMapBasedMultiset.backingMap.c();
        this.c = -1;
        this.d = abstractMapBasedMultiset.backingMap.d;
    }

    public abstract Object a(int i2);

    public abstract Object b(int i2);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (((AbstractMapBasedMultiset) this.e).backingMap.d != this.d) {
                    cp.m();
                } else if (this.b >= 0) {
                    return true;
                }
                return false;
            default:
                return this.c >= 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Serializable serializable = this.e;
        switch (i2) {
            case 0:
                if (!hasNext()) {
                    gha.e();
                    return null;
                }
                Object objB = b(this.b);
                int i3 = this.b;
                this.c = i3;
                this.b = ((AbstractMapBasedMultiset) serializable).backingMap.j(i3);
                return objB;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) serializable;
                if (compactHashMap.b != this.b) {
                    cp.m();
                    return null;
                }
                if (!hasNext()) {
                    gha.e();
                    return null;
                }
                int i4 = this.c;
                this.d = i4;
                Object objA = a(i4);
                this.c = compactHashMap.getSuccessor(this.c);
                return objA;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.a;
        Serializable serializable = this.e;
        switch (i2) {
            case 0:
                AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) serializable;
                if (abstractMapBasedMultiset.backingMap.d != this.d) {
                    cp.m();
                } else {
                    rv.o(this.c != -1);
                    abstractMapBasedMultiset.size -= (long) abstractMapBasedMultiset.backingMap.n(this.c);
                    this.b = abstractMapBasedMultiset.backingMap.k(this.b, this.c);
                    this.c = -1;
                    this.d = abstractMapBasedMultiset.backingMap.d;
                }
                break;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) serializable;
                if (compactHashMap.b != this.b) {
                    cp.m();
                } else {
                    rv.o(this.d >= 0);
                    this.b += 32;
                    compactHashMap.remove(CompactHashMap.access$100(compactHashMap, this.d));
                    this.c = compactHashMap.adjustAfterRemove(this.c, this.d);
                    this.d = -1;
                }
                break;
        }
    }

    public w(CompactHashMap compactHashMap) {
        this.a = 1;
        this.e = compactHashMap;
        this.b = compactHashMap.b;
        this.c = compactHashMap.firstEntryIndex();
        this.d = -1;
    }
}

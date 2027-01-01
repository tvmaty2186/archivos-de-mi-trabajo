package com.google.common.collect;

import defpackage.d94;
import defpackage.l8c;
import defpackage.ob7;
import defpackage.rv;
import defpackage.wq6;
import defpackage.xq6;
import defpackage.xz8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractMapBasedMultiset<E> extends defpackage.z1 implements Serializable {
    private static final long serialVersionUID = 0;
    transient ob7 backingMap;
    transient long size;

    public AbstractMapBasedMultiset(int i2) {
        this.backingMap = newBackingMap(i2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i2 = objectInputStream.readInt();
        this.backingMap = newBackingMap(3);
        d94.L(this, objectInputStream, i2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        d94.c0(this, objectOutputStream);
    }

    @Override // defpackage.z1, defpackage.xq6
    public final int add(E e, int i2) {
        if (i2 == 0) {
            return count(e);
        }
        xz8.g(i2, "occurrences cannot be negative: %s", i2 > 0);
        int iF = this.backingMap.f(e);
        ob7 ob7Var = this.backingMap;
        if (iF == -1) {
            ob7Var.l(i2, e);
            this.size += (long) i2;
            return 0;
        }
        int iE = ob7Var.e(iF);
        long j = i2;
        long j2 = ((long) iE) + j;
        xz8.h(j2, "too many occurrences: %s", j2 <= 2147483647L);
        ob7 ob7Var2 = this.backingMap;
        xz8.m(iF, ob7Var2.c);
        ob7Var2.b[iF] = (int) j2;
        this.size += j;
        return iE;
    }

    public void addTo(xq6 xq6Var) {
        xq6Var.getClass();
        int iC = this.backingMap.c();
        while (iC >= 0) {
            ob7 ob7Var = this.backingMap;
            xz8.m(iC, ob7Var.c);
            xq6Var.add(ob7Var.a[iC], this.backingMap.e(iC));
            iC = this.backingMap.j(iC);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0L;
    }

    @Override // defpackage.xq6
    public final int count(Object obj) {
        return this.backingMap.d(obj);
    }

    @Override // defpackage.z1
    public final int distinctElements() {
        return this.backingMap.c;
    }

    @Override // defpackage.z1
    public final Iterator<E> elementIterator() {
        return new v(this, 0);
    }

    @Override // defpackage.z1
    public final Iterator<wq6> entryIterator() {
        return new v(this, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return a2.i(this);
    }

    public abstract ob7 newBackingMap(int i2);

    @Override // defpackage.xq6
    public final int remove(Object obj, int i2) {
        if (i2 == 0) {
            return count(obj);
        }
        xz8.g(i2, "occurrences cannot be negative: %s", i2 > 0);
        int iF = this.backingMap.f(obj);
        if (iF == -1) {
            return 0;
        }
        int iE = this.backingMap.e(iF);
        ob7 ob7Var = this.backingMap;
        if (iE > i2) {
            xz8.m(iF, ob7Var.c);
            ob7Var.b[iF] = iE - i2;
        } else {
            ob7Var.n(iF);
            i2 = iE;
        }
        this.size -= (long) i2;
        return iE;
    }

    @Override // defpackage.z1, defpackage.xq6
    public final boolean setCount(E e, int i2, int i3) {
        rv.k(i2, "oldCount");
        rv.k(i3, "newCount");
        int iF = this.backingMap.f(e);
        if (iF == -1) {
            if (i2 != 0) {
                return false;
            }
            if (i3 > 0) {
                this.backingMap.l(i3, e);
                this.size += (long) i3;
            }
            return true;
        }
        if (this.backingMap.e(iF) != i2) {
            return false;
        }
        ob7 ob7Var = this.backingMap;
        if (i3 == 0) {
            ob7Var.n(iF);
            this.size -= (long) i2;
            return true;
        }
        xz8.m(iF, ob7Var.c);
        ob7Var.b[iF] = i3;
        this.size += (long) (i3 - i2);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return com.google.common.primitives.a.e(this.size);
    }

    @Override // defpackage.z1, defpackage.xq6
    public final int setCount(E e, int i2) {
        int iL;
        rv.k(i2, "count");
        ob7 ob7Var = this.backingMap;
        if (i2 == 0) {
            ob7Var.getClass();
            iL = ob7Var.m(e, l8c.w(e));
        } else {
            iL = ob7Var.l(i2, e);
        }
        this.size += (long) (i2 - iL);
        return iL;
    }
}

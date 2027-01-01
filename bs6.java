package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bs6 implements List, dl5 {
    public final es6 a;

    public bs6(es6 es6Var) {
        this.a = es6Var;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.a.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        es6 es6Var = this.a;
        return es6Var.d(es6Var.c, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.a.e();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.f(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.a.f(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        r34.e(i2, this);
        return this.a.a[i2];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.a.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.a.i();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ds6(this, 0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        es6 es6Var = this.a;
        int i2 = es6Var.c;
        if (i2 <= 0) {
            return -1;
        }
        int i3 = i2 - 1;
        Object[] objArr = es6Var.a;
        while (!Intrinsics.b(obj, objArr[i3])) {
            i3--;
            if (i3 < 0) {
                return -1;
            }
        }
        return i3;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ds6(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        r34.e(i2, this);
        return this.a.m(i2);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        es6 es6Var = this.a;
        int i2 = es6Var.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            es6Var.k(it.next());
        }
        return i2 != es6Var.c;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        es6 es6Var = this.a;
        int i2 = es6Var.c;
        for (int i3 = i2 - 1; -1 < i3; i3--) {
            if (!collection.contains(es6Var.a[i3])) {
                es6Var.m(i3);
            }
        }
        return i2 != es6Var.c;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        r34.e(i2, this);
        Object[] objArr = this.a.a;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.a.c;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        r34.f(i2, i3, this);
        return new cs6(this, i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return xz8.Q(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return xz8.R(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        this.a.a(i2, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new ds6(this, i2);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        return this.a.d(i2, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.a.k(obj);
    }
}

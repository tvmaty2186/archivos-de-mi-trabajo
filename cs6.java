package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cs6 implements List, dl5 {
    public final List a;
    public final int b;
    public int c;

    public cs6(List list, int i2, int i3) {
        this.a = list;
        this.b = i2;
        this.c = i3;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        this.a.add(i2 + this.b, obj);
        this.c++;
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        this.a.addAll(i2 + this.b, collection);
        this.c = collection.size() + this.c;
        return collection.size() > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i2 = this.c - 1;
        int i3 = this.b;
        if (i3 <= i2) {
            while (true) {
                this.a.remove(i2);
                if (i2 == i3) {
                    break;
                } else {
                    i2--;
                }
            }
        }
        this.c = i3;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i2 = this.c;
        for (int i3 = this.b; i3 < i2; i3++) {
            if (Intrinsics.b(this.a.get(i3), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        r34.e(i2, this);
        return this.a.get(i2 + this.b);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i2 = this.c;
        int i3 = this.b;
        for (int i4 = i3; i4 < i2; i4++) {
            if (Intrinsics.b(this.a.get(i4), obj)) {
                return i4 - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.c == this.b;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ds6(this, 0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i2 = this.c - 1;
        int i3 = this.b;
        if (i3 > i2) {
            return -1;
        }
        while (!Intrinsics.b(this.a.get(i2), obj)) {
            if (i2 == i3) {
                return -1;
            }
            i2--;
        }
        return i2 - i3;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ds6(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i2 = this.c;
        for (int i3 = this.b; i3 < i2; i3++) {
            List list = this.a;
            if (Intrinsics.b(list.get(i3), obj)) {
                list.remove(i3);
                this.c--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i2 = this.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i2 != this.c;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i2 = this.c;
        int i3 = i2 - 1;
        int i4 = this.b;
        if (i4 <= i3) {
            while (true) {
                List list = this.a;
                if (!collection.contains(list.get(i3))) {
                    list.remove(i3);
                    this.c--;
                }
                if (i3 == i4) {
                    break;
                }
                i3--;
            }
        }
        return i2 != this.c;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        r34.e(i2, this);
        return this.a.set(i2 + this.b, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.c - this.b;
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
    public final ListIterator listIterator(int i2) {
        return new ds6(this, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i2 = this.c;
        this.c = i2 + 1;
        this.a.add(i2, obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.a.addAll(this.c, collection);
        this.c = collection.size() + this.c;
        return collection.size() > 0;
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        r34.e(i2, this);
        Object objRemove = this.a.remove(i2 + this.b);
        this.c--;
        return objRemove;
    }
}

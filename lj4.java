package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lj4 implements List, bl5 {
    public Object[] a = new Object[16];
    public long[] b = new long[16];
    public int c = -1;
    public int d;

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final long b() {
        long jA = d12.a(Float.POSITIVE_INFINITY, false);
        int i2 = this.c + 1;
        int i3 = this.d - 1;
        if (i2 <= i3) {
            while (true) {
                long j = this.b[i2];
                if (e94.m(j, jA) < 0) {
                    jA = j;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (4294967295L & jA)) != 0) {
                    return jA;
                }
                if (i2 != i3) {
                    i2++;
                }
            }
        }
        return jA;
    }

    public final void c(Object obj, float f, boolean z, Function0 function0) {
        int i2 = this.c;
        int i3 = i2 + 1;
        this.c = i3;
        Object[] objArr = this.a;
        if (i3 >= objArr.length) {
            int length = objArr.length + 16;
            this.a = Arrays.copyOf(objArr, length);
            this.b = Arrays.copyOf(this.b, length);
        }
        Object[] objArr2 = this.a;
        int i4 = this.c;
        objArr2[i4] = obj;
        this.b[i4] = d12.a(f, z);
        e();
        function0.invoke();
        this.c = i2;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.c = -1;
        e();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void e() {
        int i2 = this.c + 1;
        int i3 = this.d - 1;
        if (i2 <= i3) {
            while (true) {
                this.a[i2] = null;
                if (i2 == i3) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.d = this.c + 1;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return this.a[i2];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i2 = this.d - 1;
        if (i2 < 0) {
            return -1;
        }
        int i3 = 0;
        while (!Intrinsics.b(this.a[i3], obj)) {
            if (i3 == i2) {
                return -1;
            }
            i3++;
        }
        return i3;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new jj4(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i2 = this.d;
        do {
            i2--;
            if (-1 >= i2) {
                return -1;
            }
        } while (!Intrinsics.b(this.a[i2], obj));
        return i2;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new jj4(this, 0, 7);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.d;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return new kj4(this, i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return xz8.R(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new jj4(this, i2, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return xz8.Q(this);
    }
}

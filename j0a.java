package defpackage;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b;
import androidx.compose.runtime.snapshots.c;
import androidx.compose.runtime.snapshots.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j0a implements List, dl5 {
    public final d a;
    public final int b;
    public int c;
    public int d;

    public j0a(d dVar, int i2, int i3) {
        this.a = dVar;
        this.b = i2;
        this.c = dVar.c();
        this.d = i3 - i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        b();
        int i2 = this.b + this.d;
        d dVar = this.a;
        dVar.add(i2, obj);
        this.d++;
        this.c = dVar.c();
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        b();
        int i3 = i2 + this.b;
        d dVar = this.a;
        boolean zAddAll = dVar.addAll(i3, collection);
        if (zAddAll) {
            this.d = collection.size() + this.d;
            this.c = dVar.c();
        }
        return zAddAll;
    }

    public final void b() {
        if (this.a.c() == this.c) {
            return;
        }
        cp.m();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i2;
        a aVar;
        wo9 wo9VarK;
        boolean z;
        if (this.d > 0) {
            b();
            d dVar = this.a;
            int i3 = this.b;
            int i4 = this.d + i3;
            do {
                Object obj = te6.d;
                synchronized (obj) {
                    ip9 ip9Var = dVar.a;
                    ip9Var.getClass();
                    ip9 ip9Var2 = (ip9) c.i(ip9Var);
                    i2 = ip9Var2.d;
                    aVar = ip9Var2.c;
                    Unit unit = Unit.a;
                }
                aVar.getClass();
                b bVarI = aVar.i();
                bVarI.subList(i3, i4).clear();
                a aVarI = bVarI.i();
                if (Intrinsics.b(aVarI, aVar)) {
                    break;
                }
                ip9 ip9Var3 = dVar.a;
                ip9Var3.getClass();
                synchronized (c.c) {
                    wo9VarK = c.k();
                    ip9 ip9Var4 = (ip9) c.w(ip9Var3, dVar, wo9VarK);
                    synchronized (obj) {
                        int i5 = ip9Var4.d;
                        if (i5 == i2) {
                            ip9Var4.c = aVarI;
                            ip9Var4.d = i5 + 1;
                            z = true;
                            ip9Var4.e++;
                        } else {
                            z = false;
                        }
                    }
                }
                c.n(wo9VarK, dVar);
            } while (!z);
            this.d = 0;
            this.c = this.a.c();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        b();
        te6.J(i2, this.d);
        return this.a.get(this.b + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        int i2 = this.d;
        int i3 = this.b;
        e05 it = jg8.j(i3, i2 + i3).iterator();
        while (it.c) {
            int iNextInt = it.nextInt();
            if (Intrinsics.b(obj, this.a.get(iNextInt))) {
                return iNextInt - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        int i2 = this.d;
        int i3 = this.b;
        for (int i4 = (i2 + i3) - 1; i4 >= i3; i4--) {
            if (Intrinsics.b(obj, this.a.get(i4))) {
                return i4 - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        b();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i2 - 1;
        return new ky8(ref$IntRef, this);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        b();
        int i3 = this.b + i2;
        d dVar = this.a;
        Object objRemove = dVar.remove(i3);
        this.d--;
        this.c = dVar.c();
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i2;
        a aVar;
        wo9 wo9VarK;
        boolean z;
        b();
        d dVar = this.a;
        int i3 = this.b;
        int i4 = this.d + i3;
        int size = dVar.size();
        do {
            Object obj = te6.d;
            synchronized (obj) {
                ip9 ip9Var = dVar.a;
                ip9Var.getClass();
                ip9 ip9Var2 = (ip9) c.i(ip9Var);
                i2 = ip9Var2.d;
                aVar = ip9Var2.c;
                Unit unit = Unit.a;
            }
            aVar.getClass();
            b bVarI = aVar.i();
            bVarI.subList(i3, i4).retainAll(collection);
            a aVarI = bVarI.i();
            if (Intrinsics.b(aVarI, aVar)) {
                break;
            }
            ip9 ip9Var3 = dVar.a;
            ip9Var3.getClass();
            synchronized (c.c) {
                wo9VarK = c.k();
                ip9 ip9Var4 = (ip9) c.w(ip9Var3, dVar, wo9VarK);
                synchronized (obj) {
                    int i5 = ip9Var4.d;
                    if (i5 == i2) {
                        ip9Var4.c = aVarI;
                        ip9Var4.d = i5 + 1;
                        ip9Var4.e++;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            c.n(wo9VarK, dVar);
        } while (!z);
        int size2 = size - dVar.size();
        if (size2 > 0) {
            this.c = this.a.c();
            this.d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        te6.J(i2, this.d);
        b();
        int i3 = i2 + this.b;
        d dVar = this.a;
        Object obj2 = dVar.set(i3, obj);
        this.c = dVar.c();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.d;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        if (i2 < 0 || i2 > i3 || i3 > this.d) {
            n39.J("fromIndex or toIndex are out of bounds");
            throw null;
        }
        b();
        int i4 = this.b;
        return new j0a(this.a, i2 + i4, i3 + i4);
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
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        b();
        int i3 = this.b + i2;
        d dVar = this.a;
        dVar.add(i3, obj);
        this.d++;
        this.c = dVar.c();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.d, collection);
    }
}

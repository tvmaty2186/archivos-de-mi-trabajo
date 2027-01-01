package defpackage;

import androidx.compose.runtime.snapshots.d;
import java.util.AbstractList;
import java.util.ListIterator;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jj4 implements ListIterator, bl5 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public final Object e;

    public jj4(d dVar, int i2) {
        this.a = 2;
        this.e = dVar;
        this.b = i2 - 1;
        this.c = -1;
        this.d = dVar.c();
    }

    public void a() {
        if (((AbstractList) ((ListBuilder) this.e)).modCount == this.d) {
            return;
        }
        cp.m();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i2 = this.a;
        Object obj2 = this.e;
        switch (i2) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                ListBuilder listBuilder = (ListBuilder) obj2;
                int i3 = this.b;
                this.b = i3 + 1;
                listBuilder.add(i3, obj);
                this.c = -1;
                this.d = ((AbstractList) listBuilder).modCount;
                return;
            default:
                b();
                d dVar = (d) obj2;
                dVar.add(this.b + 1, obj);
                this.c = -1;
                this.b++;
                this.d = dVar.c();
                return;
        }
    }

    public void b() {
        if (((d) this.e).c() == this.d) {
            return;
        }
        cp.m();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.a;
        Object obj = this.e;
        switch (i2) {
            case 0:
                return this.b < this.d;
            case 1:
                return this.b < ((ListBuilder) obj).length;
            default:
                return this.b < ((d) obj).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.a) {
            case 0:
                return this.b > this.c;
            case 1:
                return this.b > 0;
            default:
                return this.b >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Object obj = this.e;
        switch (i2) {
            case 0:
                Object[] objArr = ((lj4) obj).a;
                int i3 = this.b;
                this.b = i3 + 1;
                return objArr[i3];
            case 1:
                a();
                ListBuilder listBuilder = (ListBuilder) obj;
                if (this.b >= listBuilder.length) {
                    gha.e();
                    return null;
                }
                int i4 = this.b;
                this.b = i4 + 1;
                this.c = i4;
                return listBuilder.backing[this.c];
            default:
                b();
                int i5 = this.b + 1;
                this.c = i5;
                d dVar = (d) obj;
                te6.J(i5, dVar.size());
                Object obj2 = dVar.get(i5);
                this.b = i5;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.a) {
            case 0:
                return this.b - this.c;
            case 1:
                return this.b;
            default:
                return this.b + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.a;
        Object obj = this.e;
        switch (i2) {
            case 0:
                Object[] objArr = ((lj4) obj).a;
                int i3 = this.b - 1;
                this.b = i3;
                return objArr[i3];
            case 1:
                a();
                int i4 = this.b;
                if (i4 <= 0) {
                    gha.e();
                    return null;
                }
                int i5 = i4 - 1;
                this.b = i5;
                this.c = i5;
                return ((ListBuilder) obj).backing[this.c];
            default:
                b();
                d dVar = (d) obj;
                te6.J(this.b, dVar.size());
                int i6 = this.b;
                this.c = i6;
                Object obj2 = dVar.get(i6);
                this.b--;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.a) {
            case 0:
                return (this.b - this.c) - 1;
            case 1:
                return this.b - 1;
            default:
                return this.b;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i2 = this.a;
        Object obj = this.e;
        switch (i2) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ListBuilder listBuilder = (ListBuilder) obj;
                a();
                int i3 = this.c;
                if (i3 == -1) {
                    j2b.h("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                listBuilder.removeAt(i3);
                this.b = this.c;
                this.c = -1;
                this.d = ((AbstractList) listBuilder).modCount;
                return;
            default:
                b();
                d dVar = (d) obj;
                dVar.remove(this.b);
                this.b--;
                this.c = -1;
                this.d = dVar.c();
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i2 = this.a;
        Object obj2 = this.e;
        switch (i2) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i3 = this.c;
                if (i3 != -1) {
                    ((ListBuilder) obj2).set(i3, obj);
                    return;
                } else {
                    j2b.h("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                d dVar = (d) obj2;
                b();
                int i4 = this.c;
                if (i4 < 0) {
                    j2b.h("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    dVar.set(i4, obj);
                    this.d = dVar.c();
                    return;
                }
        }
    }

    public jj4(lj4 lj4Var, int i2, int i3, int i4) {
        this.a = 0;
        this.e = lj4Var;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public jj4(ListBuilder listBuilder, int i2) {
        this.a = 1;
        this.e = listBuilder;
        this.b = i2;
        this.c = -1;
        this.d = ((AbstractList) listBuilder).modCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jj4(lj4 lj4Var, int i2, int i3) {
        this(lj4Var, (i3 & 1) != 0 ? 0 : i2, 0, lj4Var.d);
        this.a = 0;
    }
}

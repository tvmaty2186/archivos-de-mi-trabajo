package defpackage;

import com.google.common.collect.LinkedListMultimap;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ut5 implements ListIterator {
    public int a;
    public tt5 b;
    public tt5 c;
    public tt5 d;
    public int e;
    public final /* synthetic */ LinkedListMultimap f;

    public ut5(LinkedListMultimap linkedListMultimap, int i2) {
        this.f = linkedListMultimap;
        this.e = linkedListMultimap.modCount;
        int size = linkedListMultimap.size();
        xz8.p(i2, size);
        if (i2 >= size / 2) {
            this.d = linkedListMultimap.tail;
            this.a = size;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size) {
                    break;
                }
                a();
                tt5 tt5Var = this.d;
                if (tt5Var == null) {
                    gha.e();
                    throw null;
                }
                this.c = tt5Var;
                this.b = tt5Var;
                this.d = tt5Var.d;
                this.a--;
                i2 = i3;
            }
        } else {
            this.b = linkedListMultimap.head;
            while (true) {
                int i4 = i2 - 1;
                if (i2 > 0) {
                    a();
                    tt5 tt5Var2 = this.b;
                    if (tt5Var2 == null) {
                        gha.e();
                        throw null;
                    }
                    this.c = tt5Var2;
                    this.d = tt5Var2;
                    this.b = tt5Var2.c;
                    this.a++;
                    i2 = i4;
                }
            }
        }
        this.c = null;
    }

    public final void a() {
        if (this.f.modCount == this.e) {
            return;
        }
        cp.m();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.b != null;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return this.d != null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        tt5 tt5Var = this.b;
        if (tt5Var == null) {
            gha.e();
            return null;
        }
        this.c = tt5Var;
        this.d = tt5Var;
        this.b = tt5Var.c;
        this.a++;
        return tt5Var;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        tt5 tt5Var = this.d;
        if (tt5Var == null) {
            gha.e();
            return null;
        }
        this.c = tt5Var;
        this.b = tt5Var;
        this.d = tt5Var.d;
        this.a--;
        return tt5Var;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        xz8.s("no calls to next() since the last call to remove()", this.c != null);
        tt5 tt5Var = this.c;
        if (tt5Var != this.b) {
            this.d = tt5Var.d;
            this.a--;
        } else {
            this.b = tt5Var.c;
        }
        LinkedListMultimap linkedListMultimap = this.f;
        linkedListMultimap.removeNode(tt5Var);
        this.c = null;
        this.e = linkedListMultimap.modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}

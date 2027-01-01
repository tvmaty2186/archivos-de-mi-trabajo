package defpackage;

import com.google.common.collect.LinkedListMultimap;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vt5 implements ListIterator {
    public final Object a;
    public int b;
    public tt5 c;
    public tt5 d;
    public tt5 e;
    public final /* synthetic */ LinkedListMultimap f;

    public vt5(LinkedListMultimap linkedListMultimap, Object obj, int i2) {
        this.f = linkedListMultimap;
        st5 st5Var = (st5) linkedListMultimap.keyToKeyList.get(obj);
        int i3 = st5Var == null ? 0 : st5Var.c;
        xz8.p(i2, i3);
        if (i2 < i3 / 2) {
            this.c = st5Var == null ? null : st5Var.a;
            while (true) {
                int i4 = i2 - 1;
                if (i2 <= 0) {
                    break;
                }
                next();
                i2 = i4;
            }
        } else {
            this.e = st5Var == null ? null : st5Var.b;
            this.b = i3;
            while (true) {
                int i5 = i2 + 1;
                if (i2 >= i3) {
                    break;
                }
                previous();
                i2 = i5;
            }
        }
        this.a = obj;
        this.d = null;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.e = this.f.addNode(this.a, obj, this.c);
        this.b++;
        this.d = null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.c != null;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.e != null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        tt5 tt5Var = this.c;
        if (tt5Var == null) {
            gha.e();
            return null;
        }
        this.d = tt5Var;
        this.e = tt5Var;
        this.c = tt5Var.e;
        this.b++;
        return tt5Var.b;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        tt5 tt5Var = this.e;
        if (tt5Var == null) {
            gha.e();
            return null;
        }
        this.d = tt5Var;
        this.c = tt5Var;
        this.e = tt5Var.f;
        this.b--;
        return tt5Var.b;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        xz8.s("no calls to next() since the last call to remove()", this.d != null);
        tt5 tt5Var = this.d;
        if (tt5Var != this.c) {
            this.e = tt5Var.f;
            this.b--;
        } else {
            this.c = tt5Var.e;
        }
        this.f.removeNode(tt5Var);
        this.d = null;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        xz8.t(this.d != null);
        this.d.b = obj;
    }

    public vt5(LinkedListMultimap linkedListMultimap, Object obj) {
        this.f = linkedListMultimap;
        this.a = obj;
        st5 st5Var = (st5) linkedListMultimap.keyToKeyList.get(obj);
        this.c = st5Var == null ? null : st5Var.a;
    }
}

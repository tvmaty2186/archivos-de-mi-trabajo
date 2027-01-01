package kotlin.collections.builders;

import defpackage.bl5;
import defpackage.cp;
import defpackage.gha;
import defpackage.j2b;
import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a implements ListIterator, bl5 {
    public final ListBuilder.BuilderSubList a;
    public int b;
    public int c = -1;
    public int d;

    public a(ListBuilder.BuilderSubList builderSubList, int i2) {
        this.a = builderSubList;
        this.b = i2;
        this.d = ((AbstractList) builderSubList).modCount;
    }

    public final void a() {
        if (((AbstractList) this.a.root).modCount == this.d) {
            return;
        }
        cp.m();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i2 = this.b;
        this.b = i2 + 1;
        ListBuilder.BuilderSubList builderSubList = this.a;
        builderSubList.add(i2, obj);
        this.c = -1;
        this.d = ((AbstractList) builderSubList).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a.length;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i2 = this.b;
        ListBuilder.BuilderSubList builderSubList = this.a;
        if (i2 >= builderSubList.length) {
            gha.e();
            return null;
        }
        int i3 = this.b;
        this.b = i3 + 1;
        this.c = i3;
        return builderSubList.backing[builderSubList.offset + this.c];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i2 = this.b;
        if (i2 <= 0) {
            gha.e();
            return null;
        }
        int i3 = i2 - 1;
        this.b = i3;
        this.c = i3;
        ListBuilder.BuilderSubList builderSubList = this.a;
        return builderSubList.backing[builderSubList.offset + this.c];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i2 = this.c;
        if (i2 == -1) {
            j2b.h("Call next() or previous() before removing element from the iterator.");
            return;
        }
        ListBuilder.BuilderSubList builderSubList = this.a;
        builderSubList.removeAt(i2);
        this.b = this.c;
        this.c = -1;
        this.d = ((AbstractList) builderSubList).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i2 = this.c;
        if (i2 != -1) {
            this.a.set(i2, obj);
        } else {
            j2b.h("Call next() or previous() before replacing element from the iterator.");
        }
    }
}

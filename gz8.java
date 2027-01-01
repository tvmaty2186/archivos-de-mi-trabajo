package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class gz8 extends i1 implements RandomAccess {
    public final Object[] a;
    public final int b;
    public int c;
    public int d;

    public gz8(Object[] objArr, int i2) {
        this.a = objArr;
        if (i2 < 0) {
            gha.i(dv9.h("ring buffer filled size should not be negative but it is ", i2));
            throw null;
        }
        if (i2 <= objArr.length) {
            this.b = objArr.length;
            this.d = i2;
        } else {
            gha.g(objArr.length, js1.m(i2, "ring buffer filled size: ", " cannot be larger than the buffer size: "));
            throw null;
        }
    }

    public final void b(int i2) {
        if (i2 < 0) {
            gha.i(dv9.h("n shouldn't be negative but it is ", i2));
            return;
        }
        if (i2 > size()) {
            gha.g(size(), js1.m(i2, "n shouldn't be greater than the buffer size: n = ", ", size = "));
            return;
        }
        if (i2 > 0) {
            int i3 = this.c;
            int i4 = this.b;
            int i5 = (i3 + i2) % i4;
            Object[] objArr = this.a;
            if (i3 > i5) {
                Arrays.fill(objArr, i3, i4, (Object) null);
                Arrays.fill(objArr, 0, i5, (Object) null);
            } else {
                Arrays.fill(objArr, i3, i5, (Object) null);
            }
            this.c = i5;
            this.d = size() - i2;
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        e1 e1Var = i1.Companion;
        int size = size();
        e1Var.getClass();
        e1.b(i2, size);
        return this.a[(this.c + i2) % this.b];
    }

    @Override // defpackage.j0
    public final int getSize() {
        return this.d;
    }

    @Override // defpackage.i1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new fz8(this);
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        if (objArr.length < size()) {
            objArr = Arrays.copyOf(objArr, size());
        }
        int size = size();
        int i2 = this.c;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr2 = this.a;
            if (i4 >= size || i2 >= this.b) {
                break;
            }
            objArr[i4] = objArr2[i2];
            i4++;
            i2++;
        }
        while (i4 < size) {
            objArr[i4] = objArr2[i3];
            i4++;
            i3++;
        }
        if (size < objArr.length) {
            objArr[size] = null;
        }
        return objArr;
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}

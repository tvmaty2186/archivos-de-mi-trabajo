package defpackage;

import com.explorestack.protobuf.w3;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dq0 extends n2 implements s35, RandomAccess, m68 {
    public static final dq0 d;
    public boolean[] b;
    public int c;

    static {
        dq0 dq0Var = new dq0(new boolean[0], 0);
        d = dq0Var;
        dq0Var.a = false;
    }

    public dq0(boolean[] zArr, int i2) {
        this.b = zArr;
        this.c = i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        if (i2 < 0 || i2 > (i3 = this.c)) {
            l57.l(this.c, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        boolean[] zArr = this.b;
        if (i3 < zArr.length) {
            System.arraycopy(zArr, i2, zArr, i2 + 1, i3 - i2);
        } else {
            boolean[] zArr2 = new boolean[v10.b(i3, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            System.arraycopy(this.b, i2, zArr2, i2 + 1, this.c - i2);
            this.b = zArr2;
        }
        this.b[i2] = zBooleanValue;
        this.c++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.n2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = w3.a;
        collection.getClass();
        if (!(collection instanceof dq0)) {
            return super.addAll(collection);
        }
        dq0 dq0Var = (dq0) collection;
        int i2 = dq0Var.c;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.c;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        boolean[] zArr = this.b;
        if (i4 > zArr.length) {
            this.b = Arrays.copyOf(zArr, i4);
        }
        System.arraycopy(dq0Var.b, 0, this.b, this.c, dq0Var.c);
        this.c = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void addBoolean(boolean z) {
        b();
        int i2 = this.c;
        boolean[] zArr = this.b;
        if (i2 == zArr.length) {
            boolean[] zArr2 = new boolean[v10.b(i2, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            this.b = zArr2;
        }
        boolean[] zArr3 = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        zArr3[i3] = z;
    }

    public final void c(int i2) {
        if (i2 < 0 || i2 >= this.c) {
            l57.l(this.c, js1.m(i2, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq0)) {
            return super.equals(obj);
        }
        dq0 dq0Var = (dq0) obj;
        if (this.c != dq0Var.c) {
            return false;
        }
        boolean[] zArr = dq0Var.b;
        for (int i2 = 0; i2 < this.c; i2++) {
            if (this.b[i2] != zArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        c(i2);
        return Boolean.valueOf(this.b[i2]);
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iC = 1;
        for (int i2 = 0; i2 < this.c; i2++) {
            iC = (iC * 31) + w3.c(this.b[i2]);
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.b[i3] == zBooleanValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // defpackage.f45
    public final f45 mutableCopyWithCapacity(int i2) {
        if (i2 >= this.c) {
            return new dq0(Arrays.copyOf(this.b, i2), this.c);
        }
        gx8.c();
        return null;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        b();
        c(i2);
        boolean[] zArr = this.b;
        boolean z = zArr[i2];
        int i3 = this.c;
        if (i2 < i3 - 1) {
            System.arraycopy(zArr, i2 + 1, zArr, i2, (i3 - i2) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        b();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        boolean[] zArr = this.b;
        System.arraycopy(zArr, i3, zArr, i2, this.c - i3);
        this.c -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        c(i2);
        boolean[] zArr = this.b;
        boolean z = zArr[i2];
        zArr[i2] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addBoolean(((Boolean) obj).booleanValue());
        return true;
    }
}

package com.google.protobuf;

import defpackage.gx8;
import defpackage.js1;
import defpackage.kd4;
import defpackage.l2c;
import defpackage.l57;
import defpackage.n68;
import defpackage.v10;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends b implements Internal.IntList, RandomAccess, n68 {
    public static final y0 c = new y0(new int[0], 0, false);
    public int[] a;
    public int b;

    public y0() {
        this(new int[10], 0, true);
    }

    public static y0 b() {
        return c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        int iIntValue = ((Integer) obj).intValue();
        ensureIsMutable();
        if (i2 < 0 || i2 > (i3 = this.b)) {
            l57.l(this.b, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        int[] iArr = this.a;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i3 - i2);
        } else {
            int[] iArr2 = new int[v10.b(i3, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.a, i2, iArr2, i2 + 1, this.b - i2);
            this.a = iArr2;
        }
        this.a[i2] = iIntValue;
        this.b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof y0)) {
            return super.addAll(collection);
        }
        y0 y0Var = (y0) collection;
        int i2 = y0Var.b;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.b;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        int[] iArr = this.a;
        if (i4 > iArr.length) {
            this.a = Arrays.copyOf(iArr, i4);
        }
        System.arraycopy(y0Var.a, 0, this.a, this.b, y0Var.b);
        this.b = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public final void addInt(int i2) {
        ensureIsMutable();
        int i3 = this.b;
        int[] iArr = this.a;
        if (i3 == iArr.length) {
            int[] iArr2 = new int[v10.b(i3, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.a = iArr2;
        }
        int[] iArr3 = this.a;
        int i4 = this.b;
        this.b = i4 + 1;
        iArr3[i4] = i2;
    }

    public final void c(int i2) {
        if (i2 < 0 || i2 >= this.b) {
            l57.l(this.b, js1.m(i2, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return super.equals(obj);
        }
        y0 y0Var = (y0) obj;
        if (this.b != y0Var.b) {
            return false;
        }
        int[] iArr = y0Var.a;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.a[i2] != iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return Integer.valueOf(getInt(i2));
    }

    @Override // com.google.protobuf.Internal.IntList
    public final int getInt(int i2) {
        c(i2);
        return this.a[i2];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.b; i3++) {
            i2 = (i2 * 31) + this.a[i3];
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.a[i3] == iIntValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Integer> mutableCopyWithCapacity2(int i2) {
        if (i2 >= this.b) {
            return new y0(Arrays.copyOf(this.a, i2), this.b, true);
        }
        gx8.c();
        return null;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        ensureIsMutable();
        c(i2);
        int[] iArr = this.a;
        int i3 = iArr[i2];
        int i4 = this.b;
        if (i2 < i4 - 1) {
            System.arraycopy(iArr, i2 + 1, iArr, i2, (i4 - i2) - 1);
        }
        this.b--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        ensureIsMutable();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.a;
        System.arraycopy(iArr, i3, iArr, i2, this.b - i3);
        this.b -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return Integer.valueOf(setInt(i2, ((Integer) obj).intValue()));
    }

    @Override // com.google.protobuf.Internal.IntList
    public final int setInt(int i2, int i3) {
        ensureIsMutable();
        c(i2);
        int[] iArr = this.a;
        int i4 = iArr[i2];
        iArr[i2] = i3;
        return i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }

    public y0(int[] iArr, int i2, boolean z) {
        super(z);
        this.a = iArr;
        this.b = i2;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addInt(((Integer) obj).intValue());
        return true;
    }
}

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
public final class a0 extends b implements Internal.DoubleList, RandomAccess, n68 {
    public static final a0 c = new a0(new double[0], 0, false);
    public double[] a;
    public int b;

    public a0() {
        this(new double[10], 0, true);
    }

    public static a0 b() {
        return c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        double dDoubleValue = ((Double) obj).doubleValue();
        ensureIsMutable();
        if (i2 < 0 || i2 > (i3 = this.b)) {
            l57.l(this.b, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        double[] dArr = this.a;
        if (i3 < dArr.length) {
            System.arraycopy(dArr, i2, dArr, i2 + 1, i3 - i2);
        } else {
            double[] dArr2 = new double[v10.b(i3, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i2);
            System.arraycopy(this.a, i2, dArr2, i2 + 1, this.b - i2);
            this.a = dArr2;
        }
        this.a[i2] = dDoubleValue;
        this.b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof a0)) {
            return super.addAll(collection);
        }
        a0 a0Var = (a0) collection;
        int i2 = a0Var.b;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.b;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        double[] dArr = this.a;
        if (i4 > dArr.length) {
            this.a = Arrays.copyOf(dArr, i4);
        }
        System.arraycopy(a0Var.a, 0, this.a, this.b, a0Var.b);
        this.b = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public final void addDouble(double d) {
        ensureIsMutable();
        int i2 = this.b;
        double[] dArr = this.a;
        if (i2 == dArr.length) {
            double[] dArr2 = new double[v10.b(i2, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i2);
            this.a = dArr2;
        }
        double[] dArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        dArr3[i3] = d;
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
        if (!(obj instanceof a0)) {
            return super.equals(obj);
        }
        a0 a0Var = (a0) obj;
        if (this.b != a0Var.b) {
            return false;
        }
        double[] dArr = a0Var.a;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (Double.doubleToLongBits(this.a[i2]) != Double.doubleToLongBits(dArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return Double.valueOf(getDouble(i2));
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public final double getDouble(int i2) {
        c(i2);
        return this.a[i2];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashLong = 1;
        for (int i2 = 0; i2 < this.b; i2++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(Double.doubleToLongBits(this.a[i2]));
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.a[i3] == dDoubleValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Double> mutableCopyWithCapacity2(int i2) {
        if (i2 >= this.b) {
            return new a0(Arrays.copyOf(this.a, i2), this.b, true);
        }
        gx8.c();
        return null;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        ensureIsMutable();
        c(i2);
        double[] dArr = this.a;
        double d = dArr[i2];
        int i3 = this.b;
        if (i2 < i3 - 1) {
            System.arraycopy(dArr, i2 + 1, dArr, i2, (i3 - i2) - 1);
        }
        this.b--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        ensureIsMutable();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        double[] dArr = this.a;
        System.arraycopy(dArr, i3, dArr, i2, this.b - i3);
        this.b -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return Double.valueOf(setDouble(i2, ((Double) obj).doubleValue()));
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public final double setDouble(int i2, double d) {
        ensureIsMutable();
        c(i2);
        double[] dArr = this.a;
        double d2 = dArr[i2];
        dArr[i2] = d;
        return d2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }

    public a0(double[] dArr, int i2, boolean z) {
        super(z);
        this.a = dArr;
        this.b = i2;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addDouble(((Double) obj).doubleValue());
        return true;
    }
}

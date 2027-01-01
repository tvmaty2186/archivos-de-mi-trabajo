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
public final class h1 extends b implements Internal.LongList, RandomAccess, n68 {
    public static final h1 c = new h1(new long[0], 0, false);
    public long[] a;
    public int b;

    public h1() {
        this(new long[10], 0, true);
    }

    public static h1 b() {
        return c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        long jLongValue = ((Long) obj).longValue();
        ensureIsMutable();
        if (i2 < 0 || i2 > (i3 = this.b)) {
            l57.l(this.b, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        long[] jArr = this.a;
        if (i3 < jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i3 - i2);
        } else {
            long[] jArr2 = new long[v10.b(i3, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            System.arraycopy(this.a, i2, jArr2, i2 + 1, this.b - i2);
            this.a = jArr2;
        }
        this.a[i2] = jLongValue;
        this.b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof h1)) {
            return super.addAll(collection);
        }
        h1 h1Var = (h1) collection;
        int i2 = h1Var.b;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.b;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        long[] jArr = this.a;
        if (i4 > jArr.length) {
            this.a = Arrays.copyOf(jArr, i4);
        }
        System.arraycopy(h1Var.a, 0, this.a, this.b, h1Var.b);
        this.b = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public final void addLong(long j) {
        ensureIsMutable();
        int i2 = this.b;
        long[] jArr = this.a;
        if (i2 == jArr.length) {
            long[] jArr2 = new long[v10.b(i2, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            this.a = jArr2;
        }
        long[] jArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        jArr3[i3] = j;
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
        if (!(obj instanceof h1)) {
            return super.equals(obj);
        }
        h1 h1Var = (h1) obj;
        if (this.b != h1Var.b) {
            return false;
        }
        long[] jArr = h1Var.a;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.a[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return Long.valueOf(getLong(i2));
    }

    @Override // com.google.protobuf.Internal.LongList
    public final long getLong(int i2) {
        c(i2);
        return this.a[i2];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashLong = 1;
        for (int i2 = 0; i2 < this.b; i2++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(this.a[i2]);
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.a[i3] == jLongValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Long> mutableCopyWithCapacity2(int i2) {
        if (i2 >= this.b) {
            return new h1(Arrays.copyOf(this.a, i2), this.b, true);
        }
        gx8.c();
        return null;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        ensureIsMutable();
        c(i2);
        long[] jArr = this.a;
        long j = jArr[i2];
        int i3 = this.b;
        if (i2 < i3 - 1) {
            System.arraycopy(jArr, i2 + 1, jArr, i2, (i3 - i2) - 1);
        }
        this.b--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        ensureIsMutable();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.a;
        System.arraycopy(jArr, i3, jArr, i2, this.b - i3);
        this.b -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return Long.valueOf(setLong(i2, ((Long) obj).longValue()));
    }

    @Override // com.google.protobuf.Internal.LongList
    public final long setLong(int i2, long j) {
        ensureIsMutable();
        c(i2);
        long[] jArr = this.a;
        long j2 = jArr[i2];
        jArr[i2] = j;
        return j2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }

    public h1(long[] jArr, int i2, boolean z) {
        super(z);
        this.a = jArr;
        this.b = i2;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLong(((Long) obj).longValue());
        return true;
    }
}

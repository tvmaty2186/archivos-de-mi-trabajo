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
public final class h extends b implements Internal.BooleanList, RandomAccess, n68 {
    public static final h c = new h(new boolean[0], 0, false);
    public boolean[] a;
    public int b;

    public h() {
        this(new boolean[10], 0, true);
    }

    public static h b() {
        return c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ensureIsMutable();
        if (i2 < 0 || i2 > (i3 = this.b)) {
            l57.l(this.b, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        boolean[] zArr = this.a;
        if (i3 < zArr.length) {
            System.arraycopy(zArr, i2, zArr, i2 + 1, i3 - i2);
        } else {
            boolean[] zArr2 = new boolean[v10.b(i3, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            System.arraycopy(this.a, i2, zArr2, i2 + 1, this.b - i2);
            this.a = zArr2;
        }
        this.a[i2] = zBooleanValue;
        this.b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof h)) {
            return super.addAll(collection);
        }
        h hVar = (h) collection;
        int i2 = hVar.b;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.b;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        boolean[] zArr = this.a;
        if (i4 > zArr.length) {
            this.a = Arrays.copyOf(zArr, i4);
        }
        System.arraycopy(hVar.a, 0, this.a, this.b, hVar.b);
        this.b = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public final void addBoolean(boolean z) {
        ensureIsMutable();
        int i2 = this.b;
        boolean[] zArr = this.a;
        if (i2 == zArr.length) {
            boolean[] zArr2 = new boolean[v10.b(i2, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            this.a = zArr2;
        }
        boolean[] zArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        zArr3[i3] = z;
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
        if (!(obj instanceof h)) {
            return super.equals(obj);
        }
        h hVar = (h) obj;
        if (this.b != hVar.b) {
            return false;
        }
        boolean[] zArr = hVar.a;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.a[i2] != zArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return Boolean.valueOf(getBoolean(i2));
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public final boolean getBoolean(int i2) {
        c(i2);
        return this.a[i2];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashBoolean = 1;
        for (int i2 = 0; i2 < this.b; i2++) {
            iHashBoolean = (iHashBoolean * 31) + Internal.hashBoolean(this.a[i2]);
        }
        return iHashBoolean;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.a[i3] == zBooleanValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Boolean> mutableCopyWithCapacity2(int i2) {
        if (i2 >= this.b) {
            return new h(Arrays.copyOf(this.a, i2), this.b, true);
        }
        gx8.c();
        return null;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        ensureIsMutable();
        c(i2);
        boolean[] zArr = this.a;
        boolean z = zArr[i2];
        int i3 = this.b;
        if (i2 < i3 - 1) {
            System.arraycopy(zArr, i2 + 1, zArr, i2, (i3 - i2) - 1);
        }
        this.b--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        ensureIsMutable();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        boolean[] zArr = this.a;
        System.arraycopy(zArr, i3, zArr, i2, this.b - i3);
        this.b -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return Boolean.valueOf(setBoolean(i2, ((Boolean) obj).booleanValue()));
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public final boolean setBoolean(int i2, boolean z) {
        ensureIsMutable();
        c(i2);
        boolean[] zArr = this.a;
        boolean z2 = zArr[i2];
        zArr[i2] = z;
        return z2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }

    public h(boolean[] zArr, int i2, boolean z) {
        super(z);
        this.a = zArr;
        this.b = i2;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addBoolean(((Boolean) obj).booleanValue());
        return true;
    }
}

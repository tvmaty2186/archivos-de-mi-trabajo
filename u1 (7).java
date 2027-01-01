package com.google.protobuf;

import defpackage.gx8;
import defpackage.js1;
import defpackage.l57;
import defpackage.v10;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends b implements RandomAccess {
    public static final u1 c = new u1(new Object[0], 0, false);
    public Object[] a;
    public int b;

    public u1(Object[] objArr, int i2, boolean z) {
        super(z);
        this.a = objArr;
        this.b = i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        ensureIsMutable();
        if (i2 < 0 || i2 > (i3 = this.b)) {
            l57.l(this.b, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        Object[] objArr = this.a;
        if (i3 < objArr.length) {
            System.arraycopy(objArr, i2, objArr, i2 + 1, i3 - i2);
        } else {
            Object[] objArr2 = new Object[v10.b(i3, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i2);
            System.arraycopy(this.a, i2, objArr2, i2 + 1, this.b - i2);
            this.a = objArr2;
        }
        this.a[i2] = obj;
        this.b++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i2) {
        if (i2 < 0 || i2 >= this.b) {
            l57.l(this.b, js1.m(i2, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        b(i2);
        return this.a[i2];
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList mutableCopyWithCapacity2(int i2) {
        if (i2 >= this.b) {
            return new u1(Arrays.copyOf(this.a, i2), this.b, true);
        }
        gx8.c();
        return null;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        ensureIsMutable();
        b(i2);
        Object[] objArr = this.a;
        Object obj = objArr[i2];
        int i3 = this.b;
        if (i2 < i3 - 1) {
            System.arraycopy(objArr, i2 + 1, objArr, i2, (i3 - i2) - 1);
        }
        this.b--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        ensureIsMutable();
        b(i2);
        Object[] objArr = this.a;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ensureIsMutable();
        int i2 = this.b;
        Object[] objArr = this.a;
        if (i2 == objArr.length) {
            this.a = Arrays.copyOf(objArr, ((i2 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        objArr2[i3] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}

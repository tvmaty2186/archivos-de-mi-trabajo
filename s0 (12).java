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
public final class s0 extends b implements Internal.FloatList, RandomAccess, n68 {
    public static final s0 c = new s0(new float[0], 0, false);
    public float[] a;
    public int b;

    public s0() {
        this(new float[10], 0, true);
    }

    public static s0 b() {
        return c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        float fFloatValue = ((Float) obj).floatValue();
        ensureIsMutable();
        if (i2 < 0 || i2 > (i3 = this.b)) {
            l57.l(this.b, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        float[] fArr = this.a;
        if (i3 < fArr.length) {
            System.arraycopy(fArr, i2, fArr, i2 + 1, i3 - i2);
        } else {
            float[] fArr2 = new float[v10.b(i3, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            System.arraycopy(this.a, i2, fArr2, i2 + 1, this.b - i2);
            this.a = fArr2;
        }
        this.a[i2] = fFloatValue;
        this.b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof s0)) {
            return super.addAll(collection);
        }
        s0 s0Var = (s0) collection;
        int i2 = s0Var.b;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.b;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        float[] fArr = this.a;
        if (i4 > fArr.length) {
            this.a = Arrays.copyOf(fArr, i4);
        }
        System.arraycopy(s0Var.a, 0, this.a, this.b, s0Var.b);
        this.b = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public final void addFloat(float f) {
        ensureIsMutable();
        int i2 = this.b;
        float[] fArr = this.a;
        if (i2 == fArr.length) {
            float[] fArr2 = new float[v10.b(i2, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            this.a = fArr2;
        }
        float[] fArr3 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        fArr3[i3] = f;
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
        if (!(obj instanceof s0)) {
            return super.equals(obj);
        }
        s0 s0Var = (s0) obj;
        if (this.b != s0Var.b) {
            return false;
        }
        float[] fArr = s0Var.a;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (Float.floatToIntBits(this.a[i2]) != Float.floatToIntBits(fArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return Float.valueOf(getFloat(i2));
    }

    @Override // com.google.protobuf.Internal.FloatList
    public final float getFloat(int i2) {
        c(i2);
        return this.a[i2];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i2 = 0; i2 < this.b; i2++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.a[i2]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.a[i3] == fFloatValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Float> mutableCopyWithCapacity2(int i2) {
        if (i2 >= this.b) {
            return new s0(Arrays.copyOf(this.a, i2), this.b, true);
        }
        gx8.c();
        return null;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        ensureIsMutable();
        c(i2);
        float[] fArr = this.a;
        float f = fArr[i2];
        int i3 = this.b;
        if (i2 < i3 - 1) {
            System.arraycopy(fArr, i2 + 1, fArr, i2, (i3 - i2) - 1);
        }
        this.b--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        ensureIsMutable();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        float[] fArr = this.a;
        System.arraycopy(fArr, i3, fArr, i2, this.b - i3);
        this.b -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return Float.valueOf(setFloat(i2, ((Float) obj).floatValue()));
    }

    @Override // com.google.protobuf.Internal.FloatList
    public final float setFloat(int i2, float f) {
        ensureIsMutable();
        c(i2);
        float[] fArr = this.a;
        float f2 = fArr[i2];
        fArr[i2] = f;
        return f2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }

    public s0(float[] fArr, int i2, boolean z) {
        super(z);
        this.a = fArr;
        this.b = i2;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addFloat(((Float) obj).floatValue());
        return true;
    }
}

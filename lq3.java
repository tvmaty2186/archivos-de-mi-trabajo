package defpackage;

import com.explorestack.protobuf.w3;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class lq3 extends n2 implements a45, RandomAccess, m68 {
    public static final lq3 d;
    public float[] b;
    public int c;

    static {
        lq3 lq3Var = new lq3(new float[0], 0);
        d = lq3Var;
        lq3Var.a = false;
    }

    public lq3(float[] fArr, int i2) {
        this.b = fArr;
        this.c = i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        float fFloatValue = ((Float) obj).floatValue();
        b();
        if (i2 < 0 || i2 > (i3 = this.c)) {
            l57.l(this.c, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        float[] fArr = this.b;
        if (i3 < fArr.length) {
            System.arraycopy(fArr, i2, fArr, i2 + 1, i3 - i2);
        } else {
            float[] fArr2 = new float[v10.b(i3, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            System.arraycopy(this.b, i2, fArr2, i2 + 1, this.c - i2);
            this.b = fArr2;
        }
        this.b[i2] = fFloatValue;
        this.c++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.n2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = w3.a;
        collection.getClass();
        if (!(collection instanceof lq3)) {
            return super.addAll(collection);
        }
        lq3 lq3Var = (lq3) collection;
        int i2 = lq3Var.c;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.c;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        float[] fArr = this.b;
        if (i4 > fArr.length) {
            this.b = Arrays.copyOf(fArr, i4);
        }
        System.arraycopy(lq3Var.b, 0, this.b, this.c, lq3Var.c);
        this.c = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void addFloat(float f) {
        b();
        int i2 = this.c;
        float[] fArr = this.b;
        if (i2 == fArr.length) {
            float[] fArr2 = new float[v10.b(i2, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            this.b = fArr2;
        }
        float[] fArr3 = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        fArr3[i3] = f;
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
        if (!(obj instanceof lq3)) {
            return super.equals(obj);
        }
        lq3 lq3Var = (lq3) obj;
        if (this.c != lq3Var.c) {
            return false;
        }
        float[] fArr = lq3Var.b;
        for (int i2 = 0; i2 < this.c; i2++) {
            if (Float.floatToIntBits(this.b[i2]) != Float.floatToIntBits(fArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        c(i2);
        return Float.valueOf(this.b[i2]);
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i2 = 0; i2 < this.c; i2++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.b[i2]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.b[i3] == fFloatValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // defpackage.f45
    public final f45 mutableCopyWithCapacity(int i2) {
        if (i2 >= this.c) {
            return new lq3(Arrays.copyOf(this.b, i2), this.c);
        }
        gx8.c();
        return null;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        b();
        c(i2);
        float[] fArr = this.b;
        float f = fArr[i2];
        int i3 = this.c;
        if (i2 < i3 - 1) {
            System.arraycopy(fArr, i2 + 1, fArr, i2, (i3 - i2) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        b();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        float[] fArr = this.b;
        System.arraycopy(fArr, i3, fArr, i2, this.c - i3);
        this.c -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        b();
        c(i2);
        float[] fArr = this.b;
        float f = fArr[i2];
        fArr[i2] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addFloat(((Float) obj).floatValue());
        return true;
    }
}

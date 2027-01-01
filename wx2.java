package defpackage;

import com.explorestack.protobuf.w3;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wx2 extends n2 implements t35, RandomAccess, m68 {
    public static final wx2 d;
    public double[] b;
    public int c;

    static {
        wx2 wx2Var = new wx2(new double[0], 0);
        d = wx2Var;
        wx2Var.a = false;
    }

    public wx2(double[] dArr, int i2) {
        this.b = dArr;
        this.c = i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        if (i2 < 0 || i2 > (i3 = this.c)) {
            l57.l(this.c, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        double[] dArr = this.b;
        if (i3 < dArr.length) {
            System.arraycopy(dArr, i2, dArr, i2 + 1, i3 - i2);
        } else {
            double[] dArr2 = new double[v10.b(i3, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i2);
            System.arraycopy(this.b, i2, dArr2, i2 + 1, this.c - i2);
            this.b = dArr2;
        }
        this.b[i2] = dDoubleValue;
        this.c++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.n2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = w3.a;
        collection.getClass();
        if (!(collection instanceof wx2)) {
            return super.addAll(collection);
        }
        wx2 wx2Var = (wx2) collection;
        int i2 = wx2Var.c;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.c;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        double[] dArr = this.b;
        if (i4 > dArr.length) {
            this.b = Arrays.copyOf(dArr, i4);
        }
        System.arraycopy(wx2Var.b, 0, this.b, this.c, wx2Var.c);
        this.c = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void addDouble(double d2) {
        b();
        int i2 = this.c;
        double[] dArr = this.b;
        if (i2 == dArr.length) {
            double[] dArr2 = new double[v10.b(i2, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i2);
            this.b = dArr2;
        }
        double[] dArr3 = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        dArr3[i3] = d2;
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
        if (!(obj instanceof wx2)) {
            return super.equals(obj);
        }
        wx2 wx2Var = (wx2) obj;
        if (this.c != wx2Var.c) {
            return false;
        }
        double[] dArr = wx2Var.b;
        for (int i2 = 0; i2 < this.c; i2++) {
            if (Double.doubleToLongBits(this.b[i2]) != Double.doubleToLongBits(dArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        c(i2);
        return Double.valueOf(this.b[i2]);
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iD = 1;
        for (int i2 = 0; i2 < this.c; i2++) {
            iD = (iD * 31) + w3.d(Double.doubleToLongBits(this.b[i2]));
        }
        return iD;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.b[i3] == dDoubleValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // defpackage.f45
    public final f45 mutableCopyWithCapacity(int i2) {
        if (i2 >= this.c) {
            return new wx2(Arrays.copyOf(this.b, i2), this.c);
        }
        gx8.c();
        return null;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        b();
        c(i2);
        double[] dArr = this.b;
        double d2 = dArr[i2];
        int i3 = this.c;
        if (i2 < i3 - 1) {
            System.arraycopy(dArr, i2 + 1, dArr, i2, (i3 - i2) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        b();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        double[] dArr = this.b;
        System.arraycopy(dArr, i3, dArr, i2, this.c - i3);
        this.c -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        c(i2);
        double[] dArr = this.b;
        double d2 = dArr[i2];
        dArr[i2] = dDoubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addDouble(((Double) obj).doubleValue());
        return true;
    }
}

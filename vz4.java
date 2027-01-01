package defpackage;

import com.explorestack.protobuf.w3;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class vz4 extends n2 implements b45, RandomAccess, m68 {
    public static final vz4 d;
    public int[] b;
    public int c;

    static {
        vz4 vz4Var = new vz4(new int[0], 0);
        d = vz4Var;
        vz4Var.a = false;
    }

    public vz4(int[] iArr, int i2) {
        this.b = iArr;
        this.c = i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i2 < 0 || i2 > (i3 = this.c)) {
            l57.l(this.c, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        int[] iArr = this.b;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i3 - i2);
        } else {
            int[] iArr2 = new int[v10.b(i3, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.b, i2, iArr2, i2 + 1, this.c - i2);
            this.b = iArr2;
        }
        this.b[i2] = iIntValue;
        this.c++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.n2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = w3.a;
        collection.getClass();
        if (!(collection instanceof vz4)) {
            return super.addAll(collection);
        }
        vz4 vz4Var = (vz4) collection;
        int i2 = vz4Var.c;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.c;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        int[] iArr = this.b;
        if (i4 > iArr.length) {
            this.b = Arrays.copyOf(iArr, i4);
        }
        System.arraycopy(vz4Var.b, 0, this.b, this.c, vz4Var.c);
        this.c = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void addInt(int i2) {
        b();
        int i3 = this.c;
        int[] iArr = this.b;
        if (i3 == iArr.length) {
            int[] iArr2 = new int[v10.b(i3, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.b = iArr2;
        }
        int[] iArr3 = this.b;
        int i4 = this.c;
        this.c = i4 + 1;
        iArr3[i4] = i2;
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
        if (!(obj instanceof vz4)) {
            return super.equals(obj);
        }
        vz4 vz4Var = (vz4) obj;
        if (this.c != vz4Var.c) {
            return false;
        }
        int[] iArr = vz4Var.b;
        for (int i2 = 0; i2 < this.c; i2++) {
            if (this.b[i2] != iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return Integer.valueOf(getInt(i2));
    }

    public final int getInt(int i2) {
        c(i2);
        return this.b[i2];
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.c; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.b[i3] == iIntValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // defpackage.f45
    public final f45 mutableCopyWithCapacity(int i2) {
        if (i2 >= this.c) {
            return new vz4(Arrays.copyOf(this.b, i2), this.c);
        }
        gx8.c();
        return null;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        b();
        c(i2);
        int[] iArr = this.b;
        int i3 = iArr[i2];
        int i4 = this.c;
        if (i2 < i4 - 1) {
            System.arraycopy(iArr, i2 + 1, iArr, i2, (i4 - i2) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        b();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.b;
        System.arraycopy(iArr, i3, iArr, i2, this.c - i3);
        this.c -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return Integer.valueOf(setInt(i2, ((Integer) obj).intValue()));
    }

    public final int setInt(int i2, int i3) {
        b();
        c(i2);
        int[] iArr = this.b;
        int i4 = iArr[i2];
        iArr[i2] = i3;
        return i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addInt(((Integer) obj).intValue());
        return true;
    }
}

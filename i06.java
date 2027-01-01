package defpackage;

import com.explorestack.protobuf.w3;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i06 extends n2 implements e45, RandomAccess, m68 {
    public static final i06 d;
    public long[] b;
    public int c;

    static {
        i06 i06Var = new i06(new long[0], 0);
        d = i06Var;
        i06Var.a = false;
    }

    public i06(long[] jArr, int i2) {
        this.b = jArr;
        this.c = i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i2 < 0 || i2 > (i3 = this.c)) {
            l57.l(this.c, js1.m(i2, "Index:", ", Size:"));
            return;
        }
        long[] jArr = this.b;
        if (i3 < jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i3 - i2);
        } else {
            long[] jArr2 = new long[v10.b(i3, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            System.arraycopy(this.b, i2, jArr2, i2 + 1, this.c - i2);
            this.b = jArr2;
        }
        this.b[i2] = jLongValue;
        this.c++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.n2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = w3.a;
        collection.getClass();
        if (!(collection instanceof i06)) {
            return super.addAll(collection);
        }
        i06 i06Var = (i06) collection;
        int i2 = i06Var.c;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.c;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        long[] jArr = this.b;
        if (i4 > jArr.length) {
            this.b = Arrays.copyOf(jArr, i4);
        }
        System.arraycopy(i06Var.b, 0, this.b, this.c, i06Var.c);
        this.c = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void addLong(long j) {
        b();
        int i2 = this.c;
        long[] jArr = this.b;
        if (i2 == jArr.length) {
            long[] jArr2 = new long[v10.b(i2, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            this.b = jArr2;
        }
        long[] jArr3 = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        jArr3[i3] = j;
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
        if (!(obj instanceof i06)) {
            return super.equals(obj);
        }
        i06 i06Var = (i06) obj;
        if (this.c != i06Var.c) {
            return false;
        }
        long[] jArr = i06Var.b;
        for (int i2 = 0; i2 < this.c; i2++) {
            if (this.b[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return Long.valueOf(getLong(i2));
    }

    public final long getLong(int i2) {
        c(i2);
        return this.b[i2];
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iD = 1;
        for (int i2 = 0; i2 < this.c; i2++) {
            iD = (iD * 31) + w3.d(this.b[i2]);
        }
        return iD;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.b[i3] == jLongValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // defpackage.f45
    public final f45 mutableCopyWithCapacity(int i2) {
        if (i2 >= this.c) {
            return new i06(Arrays.copyOf(this.b, i2), this.c);
        }
        gx8.c();
        return null;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        b();
        c(i2);
        long[] jArr = this.b;
        long j = jArr[i2];
        int i3 = this.c;
        if (i2 < i3 - 1) {
            System.arraycopy(jArr, i2 + 1, jArr, i2, (i3 - i2) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        b();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.b;
        System.arraycopy(jArr, i3, jArr, i2, this.c - i3);
        this.c -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        c(i2);
        long[] jArr = this.b;
        long j = jArr[i2];
        jArr[i2] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLong(((Long) obj).longValue());
        return true;
    }
}

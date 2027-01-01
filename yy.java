package defpackage;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yy implements Collection, Set, cl5, gl5 {
    public int[] a = abc.c;
    public Object[] b = abc.e;
    public int c;

    public yy(int i2) {
        if (i2 > 0) {
            xz8.b(this, i2);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i2;
        int iF;
        int i3 = this.c;
        if (obj == null) {
            iF = xz8.F(this, null, 0);
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iF = xz8.F(this, obj, iHashCode);
        }
        if (iF >= 0) {
            return false;
        }
        int i4 = ~iF;
        int[] iArr = this.a;
        if (i3 >= iArr.length) {
            int i5 = 8;
            if (i3 >= 8) {
                i5 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.b;
            int[] iArr2 = new int[i5];
            this.a = iArr2;
            this.b = new Object[i5];
            if (i3 != this.c) {
                cp.m();
                return false;
            }
            if (iArr2.length != 0) {
                lz.h(iArr.length, 6, iArr, iArr2);
                lz.i(objArr, 0, this.b, objArr.length, 6);
            }
        }
        if (i4 < i3) {
            int[] iArr3 = this.a;
            int i6 = i4 + 1;
            lz.f(i6, i4, i3, iArr3, iArr3);
            Object[] objArr2 = this.b;
            lz.g(objArr2, i6, objArr2, i4, i3);
        }
        int i7 = this.c;
        if (i3 == i7) {
            int[] iArr4 = this.a;
            if (i4 < iArr4.length) {
                iArr4[i4] = i2;
                this.b[i4] = obj;
                this.c = i7 + 1;
                return true;
            }
        }
        cp.m();
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.c;
        int i2 = this.c;
        int[] iArr = this.a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.b;
            int[] iArr2 = new int[size];
            this.a = iArr2;
            this.b = new Object[size];
            if (i2 > 0) {
                lz.h(i2, 6, iArr, iArr2);
                lz.i(objArr, 0, this.b, this.c, 6);
            }
        }
        if (this.c != i2) {
            cp.m();
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final Object b(int i2) {
        int i3 = this.c;
        Object[] objArr = this.b;
        Object obj = objArr[i2];
        if (i3 <= 1) {
            clear();
            return obj;
        }
        int i4 = i3 - 1;
        int[] iArr = this.a;
        if (iArr.length <= 8 || i3 >= iArr.length / 3) {
            if (i2 < i4) {
                int i5 = i2 + 1;
                lz.f(i2, i5, i3, iArr, iArr);
                Object[] objArr2 = this.b;
                lz.g(objArr2, i2, objArr2, i5, i3);
            }
            this.b[i4] = null;
        } else {
            int i6 = i3 > 8 ? i3 + (i3 >> 1) : 8;
            int[] iArr2 = new int[i6];
            this.a = iArr2;
            this.b = new Object[i6];
            if (i2 > 0) {
                lz.h(i2, 6, iArr, iArr2);
                lz.i(objArr, 0, this.b, i2, 6);
            }
            if (i2 < i4) {
                int i7 = i2 + 1;
                lz.f(i2, i7, i3, iArr, this.a);
                lz.g(objArr, i2, this.b, i7, i3);
            }
        }
        if (i3 == this.c) {
            this.c = i4;
            return obj;
        }
        cp.m();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.c != 0) {
            this.a = abc.c;
            this.b = abc.e;
            this.c = 0;
        }
        if (this.c == 0) {
            return;
        }
        cp.m();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? xz8.F(this, null, 0) : xz8.F(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i2 = this.c;
            for (int i3 = 0; i3 < i2; i3++) {
                if (!((Set) obj).contains(this.b[i3])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.a;
        int i2 = this.c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new xy(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iF = obj == null ? xz8.F(this, null, 0) : xz8.F(this, obj, obj.hashCode());
        if (iF < 0) {
            return false;
        }
        b(iF);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i2 = this.c - 1; -1 < i2; i2--) {
            if (!CollectionsKt.H(collection, this.b[i2])) {
                b(i2);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        Object[] objArrC = n39.C(this.c, objArr);
        lz.g(this.b, 0, objArrC, 0, this.c);
        return objArrC;
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.c * 14);
        sb.append('{');
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.b[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return lz.l(this.b, 0, this.c);
    }
}

package defpackage;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rn9 extends a {
    public static final rn9 b = new rn9(new Object[0]);
    public final Object[] a;

    public rn9(Object[] objArr) {
        this.a = objArr;
        int length = objArr.length;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a b(int i2, Object obj) {
        f94.k(i2, size());
        if (i2 == size()) {
            return c(obj);
        }
        int size = size();
        Object[] objArr = this.a;
        if (size < 32) {
            Object[] objArr2 = new Object[size() + 1];
            lz.i(objArr, 0, objArr2, i2, 6);
            lz.g(objArr, i2 + 1, objArr2, i2, size());
            objArr2[i2] = obj;
            return new rn9(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        lz.g(objArr, i2 + 1, objArrCopyOf, i2, size() - 1);
        objArrCopyOf[i2] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new op7(size() + 1, 0, objArrCopyOf, objArr3);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a c(Object obj) {
        int size = size();
        Object[] objArr = this.a;
        if (size < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
            objArrCopyOf[size()] = obj;
            return new rn9(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new op7(size() + 1, 0, objArr, objArr2);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a e(Collection collection) {
        if (collection.size() + size() > 32) {
            b bVarI = i();
            bVarI.addAll(collection);
            return bVarI.i();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.a, collection.size() + size());
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new rn9(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        f94.j(i2, size());
        return this.a[i2];
    }

    @Override // defpackage.j0
    public final int getSize() {
        return this.a.length;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final b i() {
        return new b(this, null, this.a, 0);
    }

    @Override // defpackage.i1, java.util.List
    public final int indexOf(Object obj) {
        return oz.C(this.a, obj);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a l(Function1 function1) {
        int size = size();
        int size2 = size();
        Object[] objArr = this.a;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i2 = 0; i2 < size2; i2++) {
            Object obj = objArr[i2];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    size = i2;
                }
            } else if (z) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        return size == 0 ? b : new rn9(lz.l(objArrCopyOf, 0, size));
    }

    @Override // defpackage.i1, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.a;
        objArr.getClass();
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i2 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i2 >= 0) {
                        length = i2;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i3 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    length2 = i3;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.i1, java.util.List
    public final ListIterator listIterator(int i2) {
        f94.k(i2, size());
        return new ct0(this.a, i2, size());
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a m(int i2) {
        f94.j(i2, size());
        if (size() == 1) {
            return b;
        }
        int size = size() - 1;
        Object[] objArr = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
        lz.g(objArr, i2, objArrCopyOf, i2 + 1, size());
        return new rn9(objArrCopyOf);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a n(int i2, Object obj) {
        f94.j(i2, size());
        Object[] objArr = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i2] = obj;
        return new rn9(objArrCopyOf);
    }
}

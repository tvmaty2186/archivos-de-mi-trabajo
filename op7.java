package defpackage;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class op7 extends a {
    public final Object[] a;
    public final Object[] b;
    public final int c;
    public final int d;

    public op7(int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.a = objArr;
        this.b = objArr2;
        this.c = i2;
        this.d = i3;
        if (size() > 32) {
            size();
            size();
            int length = objArr2.length;
        } else {
            n39.J("Trie-based persistent vector should have at least 33 elements, got " + size());
            throw null;
        }
    }

    public static Object[] o(Object[] objArr, int i2, int i3, Object obj, o72 o72Var) {
        int iJ = mq5.J(i3, i2);
        if (i2 == 0) {
            Object[] objArrCopyOf = iJ == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            lz.g(objArr, iJ + 1, objArrCopyOf, iJ, 31);
            o72Var.a = objArr[31];
            objArrCopyOf[iJ] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i4 = i2 - 5;
        Object obj2 = objArr[iJ];
        obj2.getClass();
        objArrCopyOf2[iJ] = o((Object[]) obj2, i4, i3, obj, o72Var);
        while (true) {
            iJ++;
            if (iJ >= 32 || objArrCopyOf2[iJ] == null) {
                break;
            }
            Object obj3 = objArr[iJ];
            obj3.getClass();
            objArrCopyOf2[iJ] = o((Object[]) obj3, i4, 0, o72Var.a, o72Var);
        }
        return objArrCopyOf2;
    }

    public static Object[] q(Object[] objArr, int i2, int i3, o72 o72Var) {
        Object[] objArrQ;
        int iJ = mq5.J(i3, i2);
        if (i2 == 5) {
            o72Var.a = objArr[iJ];
            objArrQ = null;
        } else {
            Object obj = objArr[iJ];
            obj.getClass();
            objArrQ = q((Object[]) obj, i2 - 5, i3, o72Var);
        }
        if (objArrQ == null && iJ == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iJ] = objArrQ;
        return objArrCopyOf;
    }

    public static Object[] w(int i2, int i3, Object obj, Object[] objArr) {
        int iJ = mq5.J(i3, i2);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i2 == 0) {
            objArrCopyOf[iJ] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iJ];
        obj2.getClass();
        objArrCopyOf[iJ] = w(i2 - 5, i3, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a b(int i2, Object obj) {
        f94.k(i2, size());
        if (i2 == size()) {
            return c(obj);
        }
        int iV = v();
        Object[] objArr = this.a;
        if (i2 >= iV) {
            return p(obj, objArr, i2 - iV);
        }
        o72 o72Var = new o72(null);
        return p(o72Var.a, o(objArr, this.d, i2, obj, o72Var), 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a c(Object obj) {
        int size = size() - v();
        Object[] objArr = this.a;
        Object[] objArr2 = this.b;
        if (size < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[size] = obj;
            return new op7(size() + 1, this.d, objArr, objArrCopyOf);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return r(objArr, objArr2, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        f94.j(i2, size());
        if (v() <= i2) {
            objArr = this.b;
        } else {
            Object[] objArr2 = this.a;
            for (int i3 = this.d; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[mq5.J(i2, i3)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    @Override // defpackage.j0
    public final int getSize() {
        return this.c;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final b i() {
        return new b(this, this.a, this.b, this.d);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a l(Function1 function1) {
        b bVar = new b(this, this.a, this.b, this.d);
        bVar.F(function1);
        return bVar.i();
    }

    @Override // defpackage.i1, java.util.List
    public final ListIterator listIterator(int i2) {
        f94.k(i2, size());
        return new pp7(this.a, i2, this.b, size(), (this.d / 5) + 1);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a m(int i2) {
        f94.j(i2, size());
        int iV = v();
        int i3 = this.d;
        Object[] objArr = this.a;
        return i2 >= iV ? u(objArr, iV, i3, i2 - iV) : u(t(objArr, i3, i2, new o72(this.b[0])), iV, i3, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public final a n(int i2, Object obj) {
        f94.j(i2, size());
        int iV = v();
        Object[] objArr = this.a;
        Object[] objArr2 = this.b;
        int i3 = this.d;
        if (iV > i2) {
            return new op7(size(), i3, w(i3, i2, obj, objArr), objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i2 & 31] = obj;
        return new op7(size(), i3, objArr, objArrCopyOf);
    }

    public final op7 p(Object obj, Object[] objArr, int i2) {
        int size = size() - v();
        Object[] objArr2 = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (size < 32) {
            lz.g(objArr2, i2 + 1, objArrCopyOf, i2, size);
            objArrCopyOf[i2] = obj;
            return new op7(size() + 1, this.d, objArr, objArrCopyOf);
        }
        Object obj2 = objArr2[31];
        lz.g(objArr2, i2 + 1, objArrCopyOf, i2, size - 1);
        objArrCopyOf[i2] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return r(objArr, objArrCopyOf, objArr3);
    }

    public final op7 r(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i2 = this.d;
        if (size <= (1 << i2)) {
            return new op7(size() + 1, i2, s(objArr, objArr2, i2), objArr3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i3 = i2 + 5;
        return new op7(size() + 1, i3, s(objArr4, objArr2, i3), objArr3);
    }

    public final Object[] s(Object[] objArr, Object[] objArr2, int i2) {
        int iJ = mq5.J(size() - 1, i2);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i2 == 5) {
            objArrCopyOf[iJ] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iJ] = s((Object[]) objArrCopyOf[iJ], objArr2, i2 - 5);
        return objArrCopyOf;
    }

    public final Object[] t(Object[] objArr, int i2, int i3, o72 o72Var) {
        int iJ = mq5.J(i3, i2);
        if (i2 == 0) {
            Object[] objArrCopyOf = iJ == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            lz.g(objArr, iJ, objArrCopyOf, iJ + 1, 32);
            objArrCopyOf[31] = o72Var.a;
            o72Var.a = objArr[iJ];
            return objArrCopyOf;
        }
        int iJ2 = objArr[31] == null ? mq5.J(v() - 1, i2) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i4 = i2 - 5;
        int i5 = iJ + 1;
        if (i5 <= iJ2) {
            while (true) {
                Object obj = objArrCopyOf2[iJ2];
                obj.getClass();
                objArrCopyOf2[iJ2] = t((Object[]) obj, i4, 0, o72Var);
                if (iJ2 == i5) {
                    break;
                }
                iJ2--;
            }
        }
        Object obj2 = objArrCopyOf2[iJ];
        obj2.getClass();
        objArrCopyOf2[iJ] = t((Object[]) obj2, i4, i3, o72Var);
        return objArrCopyOf2;
    }

    public final a u(Object[] objArr, int i2, int i3, int i4) {
        int size = size() - i2;
        if (size != 1) {
            Object[] objArr2 = this.b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = size - 1;
            if (i4 < i5) {
                lz.g(objArr2, i4, objArrCopyOf, i4 + 1, size);
            }
            objArrCopyOf[i5] = null;
            return new op7((i2 + size) - 1, i3, objArr, objArrCopyOf);
        }
        if (i3 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new rn9(objArr);
        }
        o72 o72Var = new o72(null);
        Object[] objArrQ = q(objArr, i3, i2 - 1, o72Var);
        objArrQ.getClass();
        Object obj = o72Var.a;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrQ[1] != null) {
            return new op7(i2, i3, objArrQ, objArr3);
        }
        Object obj2 = objArrQ[0];
        obj2.getClass();
        return new op7(i2, i3 - 5, (Object[]) obj2, objArr3);
    }

    public final int v() {
        return (size() - 1) & (-32);
    }
}

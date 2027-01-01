package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import defpackage.b2;
import defpackage.cl5;
import defpackage.ct0;
import defpackage.f1;
import defpackage.f94;
import defpackage.j1;
import defpackage.j2b;
import defpackage.lz;
import defpackage.mq5;
import defpackage.n39;
import defpackage.nka;
import defpackage.o72;
import defpackage.op7;
import defpackage.ql4;
import defpackage.qp7;
import defpackage.rn9;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends b2 implements Collection, cl5 {
    public a a;
    public Object[] b;
    public Object[] c;
    public int d;
    public ql4 e = new ql4(13);
    public Object[] f;
    public Object[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f119h;

    public b(a aVar, Object[] objArr, Object[] objArr2, int i2) {
        this.a = aVar;
        this.b = objArr;
        this.c = objArr2;
        this.d = i2;
        this.f = objArr;
        this.g = objArr2;
        this.f119h = aVar.size();
    }

    public static void j(Object[] objArr, int i2, Iterator it) {
        while (i2 < 32 && it.hasNext()) {
            objArr[i2] = it.next();
            i2++;
        }
    }

    public final void A(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i2 = this.d;
        if (size > (1 << i2)) {
            this.f = B(u(objArr), objArr2, this.d + 5);
            this.g = objArr3;
            this.d += 5;
            this.f119h = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f = objArr2;
            this.g = objArr3;
            this.f119h = size() + 1;
        } else {
            this.f = B(objArr, objArr2, i2);
            this.g = objArr3;
            this.f119h = size() + 1;
        }
    }

    public final Object[] B(Object[] objArr, Object[] objArr2, int i2) {
        int iJ = mq5.J(size() - 1, i2);
        Object[] objArrR = r(objArr);
        if (i2 == 5) {
            objArrR[iJ] = objArr2;
            return objArrR;
        }
        objArrR[iJ] = B((Object[]) objArrR[iJ], objArr2, i2 - 5);
        return objArrR;
    }

    public final int C(Function1 function1, Object[] objArr, int i2, int i3, o72 o72Var, ArrayList arrayList, ArrayList arrayList2) {
        if (p(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = o72Var.a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrT = objArr2;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj2 = objArr[i4];
            if (!((Boolean) function1.invoke(obj2)).booleanValue()) {
                if (i3 == 32) {
                    objArrT = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : t();
                    i3 = 0;
                }
                objArrT[i3] = obj2;
                i3++;
            }
        }
        o72Var.a = objArrT;
        if (objArr2 != objArrT) {
            arrayList2.add(objArr2);
        }
        return i3;
    }

    public final int D(Function1 function1, Object[] objArr, int i2, o72 o72Var) {
        Object[] objArrR = objArr;
        int i3 = i2;
        boolean z = false;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrR = r(objArr);
                    z = true;
                    i3 = i4;
                }
            } else if (z) {
                objArrR[i3] = obj;
                i3++;
            }
        }
        o72Var.a = objArrR;
        return i3;
    }

    public final int E(Function1 function1, int i2, o72 o72Var) {
        int iD = D(function1, this.g, i2, o72Var);
        Object obj = o72Var.a;
        if (iD == i2) {
            return i2;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iD, i2, (Object) null);
        this.g = objArr;
        this.f119h = size() - (i2 - iD);
        return iD;
    }

    public final boolean F(Function1 function1) {
        int i2;
        Function1 function2 = function1;
        int iL = L();
        Object[] objArrV = null;
        o72 o72Var = new o72(null);
        boolean z = false;
        if (this.f != null) {
            j1 j1VarQ = q(0);
            int iD = 32;
            while (iD == 32 && j1VarQ.hasNext()) {
                iD = D(function2, (Object[]) j1VarQ.next(), 32, o72Var);
            }
            if (iD == 32) {
                int iE = E(function2, iL, o72Var);
                if (iE == 0) {
                    x(this.f, size(), this.d);
                }
                if (iE != iL) {
                }
            } else {
                int i3 = (j1VarQ.a - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iC = iD;
                while (j1VarQ.hasNext()) {
                    iC = C(function2, (Object[]) j1VarQ.next(), 32, iC, o72Var, arrayList2, arrayList);
                    function2 = function1;
                }
                int iC2 = C(function1, this.g, iL, iC, o72Var, arrayList2, arrayList);
                Object obj = o72Var.a;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iC2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrY = this.f;
                if (zIsEmpty) {
                    objArrY.getClass();
                } else {
                    objArrY = y(objArrY, i3, this.d, arrayList.iterator());
                }
                int size = i3 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    n39.J("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.d = 0;
                } else {
                    int i4 = size - 1;
                    while (true) {
                        i2 = this.d;
                        if ((i4 >> i2) != 0) {
                            break;
                        }
                        this.d = i2 - 5;
                        Object[] objArr2 = objArrY[0];
                        objArr2.getClass();
                        objArrY = objArr2;
                    }
                    objArrV = v(objArrY, i4, i2);
                }
                this.f = objArrV;
                this.g = objArr;
                this.f119h = size + iC2;
            }
            z = true;
        } else if (E(function2, iL, o72Var) != iL) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] G(Object[] objArr, int i2, int i3, o72 o72Var) {
        int iJ = mq5.J(i3, i2);
        if (i2 == 0) {
            Object obj = objArr[iJ];
            Object[] objArrR = r(objArr);
            lz.g(objArr, iJ, objArrR, iJ + 1, 32);
            objArrR[31] = o72Var.a;
            o72Var.a = obj;
            return objArrR;
        }
        int iJ2 = objArr[31] == null ? mq5.J(I() - 1, i2) : 31;
        Object[] objArrR2 = r(objArr);
        int i4 = i2 - 5;
        int i5 = iJ + 1;
        if (i5 <= iJ2) {
            while (true) {
                Object obj2 = objArrR2[iJ2];
                obj2.getClass();
                objArrR2[iJ2] = G((Object[]) obj2, i4, 0, o72Var);
                if (iJ2 == i5) {
                    break;
                }
                iJ2--;
            }
        }
        Object obj3 = objArrR2[iJ];
        obj3.getClass();
        objArrR2[iJ] = G((Object[]) obj3, i4, i3, o72Var);
        return objArrR2;
    }

    public final Object H(Object[] objArr, int i2, int i3, int i4) {
        int size = size() - i2;
        Object[] objArr2 = this.g;
        if (size == 1) {
            Object obj = objArr2[0];
            x(objArr, i2, i3);
            return obj;
        }
        Object obj2 = objArr2[i4];
        Object[] objArrR = r(objArr2);
        lz.g(objArr2, i4, objArrR, i4 + 1, size);
        objArrR[size - 1] = null;
        this.f = objArr;
        this.g = objArrR;
        this.f119h = (i2 + size) - 1;
        this.d = i3;
        return obj2;
    }

    public final int I() {
        if (size() <= 32) {
            return 0;
        }
        return (size() - 1) & (-32);
    }

    public final Object[] J(Object[] objArr, int i2, int i3, Object obj, o72 o72Var) {
        int iJ = mq5.J(i3, i2);
        Object[] objArrR = r(objArr);
        if (i2 != 0) {
            Object obj2 = objArrR[iJ];
            obj2.getClass();
            objArrR[iJ] = J((Object[]) obj2, i2 - 5, i3, obj, o72Var);
            return objArrR;
        }
        if (objArrR != objArr) {
            ((AbstractList) this).modCount++;
        }
        o72Var.a = objArrR[iJ];
        objArrR[iJ] = obj;
        return objArrR;
    }

    public final void K(Collection collection, int i2, Object[] objArr, int i3, Object[][] objArr2, int i4, Object[] objArr3) {
        Object[] objArrT;
        if (i4 < 1) {
            n39.J("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrR = r(objArr);
        objArr2[0] = objArrR;
        int i5 = i2 & 31;
        int size = ((collection.size() + i2) - 1) & 31;
        int i6 = (i3 - i5) + size;
        if (i6 < 32) {
            lz.g(objArrR, size + 1, objArr3, i5, i3);
        } else {
            int i7 = i6 - 31;
            if (i4 == 1) {
                objArrT = objArrR;
            } else {
                objArrT = t();
                i4--;
                objArr2[i4] = objArrT;
            }
            int i8 = i3 - i7;
            lz.g(objArrR, 0, objArr3, i8, i3);
            lz.g(objArrR, size + 1, objArrT, i5, i8);
            objArr3 = objArrT;
        }
        Iterator it = collection.iterator();
        j(objArrR, i5, it);
        for (int i9 = 1; i9 < i4; i9++) {
            Object[] objArrT2 = t();
            j(objArrT2, 0, it);
            objArr2[i9] = objArrT2;
        }
        j(objArr3, 0, it);
    }

    public final int L() {
        int size = size();
        return size <= 32 ? size : size - ((size - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        f94.k(i2, size());
        if (i2 == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int I = I();
        if (i2 >= I) {
            o(obj, this.f, i2 - I);
            return;
        }
        o72 o72Var = new o72(null);
        Object[] objArr = this.f;
        objArr.getClass();
        o(o72Var.a, n(objArr, this.d, i2, obj, o72Var), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        Collection collection2;
        Object[] objArrT;
        f94.k(i2, size());
        if (i2 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i3 = (i2 >> 5) << 5;
        int size = ((collection.size() + (size() - i3)) - 1) / 32;
        if (size == 0) {
            I();
            int i4 = i2 & 31;
            int size2 = ((collection.size() + i2) - 1) & 31;
            Object[] objArr = this.g;
            Object[] objArrR = r(objArr);
            lz.g(objArr, size2 + 1, objArrR, i4, L());
            j(objArrR, i4, collection.iterator());
            this.g = objArrR;
            this.f119h = collection.size() + size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iL = L();
        int size3 = collection.size() + size();
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i2 >= I()) {
            objArrT = t();
            collection2 = collection;
            K(collection2, i2, this.g, iL, objArr2, size, objArrT);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.g;
            if (size3 > iL) {
                int i5 = size3 - iL;
                Object[] objArrS = s(i5, objArr3);
                m(collection2, i2, i5, objArr2, size, objArrS);
                objArr2 = objArr2;
                objArrT = objArrS;
            } else {
                objArrT = t();
                int i6 = iL - size3;
                lz.g(objArr3, 0, objArrT, i6, iL);
                int i7 = 32 - i6;
                Object[] objArrS2 = s(i7, this.g);
                int i8 = size - 1;
                objArr2[i8] = objArrS2;
                m(collection2, i2, i7, objArr2, i8, objArrS2);
                collection2 = collection2;
            }
        }
        this.f = z(this.f, i3, objArr2);
        this.g = objArrT;
        this.f119h = collection2.size() + size();
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        f94.j(i2, size());
        if (I() <= i2) {
            objArr = this.g;
        } else {
            Object[] objArr2 = this.f;
            objArr2.getClass();
            for (int i3 = this.d; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[mq5.J(i2, i3)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    @Override // defpackage.b2
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.f119h;
    }

    public final a i() {
        a op7Var;
        Object[] objArr = this.f;
        if (objArr == this.b && this.g == this.c) {
            op7Var = this.a;
        } else {
            this.e = new ql4(13);
            this.b = objArr;
            Object[] objArr2 = this.g;
            this.c = objArr2;
            if (objArr == null) {
                op7Var = objArr2.length == 0 ? rn9.b : new rn9(Arrays.copyOf(this.g, size()));
            } else {
                Object[] objArr3 = this.f;
                objArr3.getClass();
                op7Var = new op7(size(), this.d, objArr3, this.g);
            }
        }
        this.a = op7Var;
        return op7Var;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int l() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        f94.k(i2, size());
        return new qp7(this, i2);
    }

    public final void m(Collection collection, int i2, int i3, Object[][] objArr, int i4, Object[] objArr2) {
        if (this.f == null) {
            j2b.h("root is null");
            return;
        }
        int i5 = i2 >> 5;
        j1 j1VarQ = q(I() >> 5);
        int i6 = i4;
        Object[] objArrS = objArr2;
        while (j1VarQ.a - 1 != i5) {
            Object[] objArr3 = (Object[]) j1VarQ.previous();
            lz.g(objArr3, 0, objArrS, 32 - i3, 32);
            objArrS = s(i3, objArr3);
            i6--;
            objArr[i6] = objArrS;
        }
        Object[] objArr4 = (Object[]) j1VarQ.previous();
        int I = i4 - (((I() >> 5) - 1) - i5);
        if (I < i4) {
            objArr2 = objArr[I];
            objArr2.getClass();
        }
        K(collection, i2, objArr4, 32, objArr, I, objArr2);
    }

    public final Object[] n(Object[] objArr, int i2, int i3, Object obj, o72 o72Var) {
        Object obj2;
        int iJ = mq5.J(i3, i2);
        if (i2 == 0) {
            o72Var.a = objArr[31];
            Object[] objArrR = r(objArr);
            lz.g(objArr, iJ + 1, objArrR, iJ, 31);
            objArrR[iJ] = obj;
            return objArrR;
        }
        Object[] objArrR2 = r(objArr);
        int i4 = i2 - 5;
        Object obj3 = objArrR2[iJ];
        obj3.getClass();
        objArrR2[iJ] = n((Object[]) obj3, i4, i3, obj, o72Var);
        while (true) {
            iJ++;
            if (iJ >= 32 || (obj2 = objArrR2[iJ]) == null) {
                break;
            }
            objArrR2[iJ] = n((Object[]) obj2, i4, 0, o72Var.a, o72Var);
        }
        return objArrR2;
    }

    public final void o(Object obj, Object[] objArr, int i2) {
        int iL = L();
        Object[] objArrR = r(this.g);
        Object[] objArr2 = this.g;
        if (iL >= 32) {
            Object obj2 = objArr2[31];
            lz.g(objArr2, i2 + 1, objArrR, i2, 31);
            objArrR[i2] = obj;
            A(objArr, objArrR, u(obj2));
            return;
        }
        lz.g(objArr2, i2 + 1, objArrR, i2, iL);
        objArrR[i2] = obj;
        this.f = objArr;
        this.g = objArrR;
        this.f119h = size() + 1;
    }

    public final boolean p(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.e;
    }

    public final j1 q(int i2) {
        Object[] objArr = this.f;
        if (objArr == null) {
            j2b.h("Invalid root");
            return null;
        }
        int I = I() >> 5;
        f94.k(i2, I);
        int i3 = this.d;
        return i3 == 0 ? new ct0(objArr, i2) : new nka(objArr, i2, I, i3 / 5);
    }

    public final Object[] r(Object[] objArr) {
        if (objArr == null) {
            return t();
        }
        if (p(objArr)) {
            return objArr;
        }
        Object[] objArrT = t();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        lz.i(objArr, 0, objArrT, length, 6);
        return objArrT;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(final Collection collection) {
        return F(new Function1<Object, Boolean>() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder$removeAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(collection.contains(obj));
            }
        });
    }

    @Override // defpackage.b2
    public final Object removeAt(int i2) {
        f94.j(i2, size());
        ((AbstractList) this).modCount++;
        int I = I();
        if (i2 >= I) {
            return H(this.f, I, this.d, i2 - I);
        }
        o72 o72Var = new o72(this.g[0]);
        Object[] objArr = this.f;
        objArr.getClass();
        H(G(objArr, this.d, i2, o72Var), I, this.d, 0);
        return o72Var.a;
    }

    public final Object[] s(int i2, Object[] objArr) {
        if (p(objArr)) {
            lz.g(objArr, i2, objArr, 0, 32 - i2);
            return objArr;
        }
        Object[] objArrT = t();
        lz.g(objArr, i2, objArrT, 0, 32 - i2);
        return objArrT;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        f94.j(i2, size());
        if (I() > i2) {
            o72 o72Var = new o72(null);
            Object[] objArr = this.f;
            objArr.getClass();
            this.f = J(objArr, this.d, i2, obj, o72Var);
            return o72Var.a;
        }
        Object[] objArrR = r(this.g);
        if (objArrR != this.g) {
            ((AbstractList) this).modCount++;
        }
        int i3 = i2 & 31;
        Object obj2 = objArrR[i3];
        objArrR[i3] = obj;
        this.g = objArrR;
        return obj2;
    }

    public final Object[] t() {
        Object[] objArr = new Object[33];
        objArr[32] = this.e;
        return objArr;
    }

    public final Object[] u(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.e;
        return objArr;
    }

    public final Object[] v(Object[] objArr, int i2, int i3) {
        if (i3 < 0) {
            n39.J("shift should be positive");
            throw null;
        }
        if (i3 == 0) {
            return objArr;
        }
        int iJ = mq5.J(i2, i3);
        Object obj = objArr[iJ];
        obj.getClass();
        Object objV = v((Object[]) obj, i2, i3 - 5);
        if (iJ < 31) {
            int i4 = iJ + 1;
            if (objArr[i4] != null) {
                if (p(objArr)) {
                    Arrays.fill(objArr, i4, 32, (Object) null);
                }
                Object[] objArrT = t();
                lz.g(objArr, 0, objArrT, 0, i4);
                objArr = objArrT;
            }
        }
        if (objV == objArr[iJ]) {
            return objArr;
        }
        Object[] objArrR = r(objArr);
        objArrR[iJ] = objV;
        return objArrR;
    }

    public final Object[] w(Object[] objArr, int i2, int i3, o72 o72Var) {
        Object[] objArrW;
        int iJ = mq5.J(i3 - 1, i2);
        if (i2 == 5) {
            o72Var.a = objArr[iJ];
            objArrW = null;
        } else {
            Object obj = objArr[iJ];
            obj.getClass();
            objArrW = w((Object[]) obj, i2 - 5, i3, o72Var);
        }
        if (objArrW == null && iJ == 0) {
            return null;
        }
        Object[] objArrR = r(objArr);
        objArrR[iJ] = objArrW;
        return objArrR;
    }

    public final void x(Object[] objArr, int i2, int i3) {
        if (i3 == 0) {
            this.f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.g = objArr;
            this.f119h = i2;
            this.d = i3;
            return;
        }
        o72 o72Var = new o72(null);
        objArr.getClass();
        Object[] objArrW = w(objArr, i3, i2, o72Var);
        objArrW.getClass();
        Object obj = o72Var.a;
        obj.getClass();
        this.g = (Object[]) obj;
        this.f119h = i2;
        if (objArrW[1] == null) {
            this.f = (Object[]) objArrW[0];
            this.d = i3 - 5;
        } else {
            this.f = objArrW;
            this.d = i3;
        }
    }

    public final Object[] y(Object[] objArr, int i2, int i3, Iterator it) {
        if (!it.hasNext()) {
            n39.J("invalid buffersIterator");
            throw null;
        }
        if (i3 < 0) {
            n39.J("negative shift");
            throw null;
        }
        if (i3 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrR = r(objArr);
        int iJ = mq5.J(i2, i3);
        int i4 = i3 - 5;
        objArrR[iJ] = y((Object[]) objArrR[iJ], i2, i4, it);
        while (true) {
            iJ++;
            if (iJ >= 32 || !it.hasNext()) {
                break;
            }
            objArrR[iJ] = y((Object[]) objArrR[iJ], 0, i4, it);
        }
        return objArrR;
    }

    public final Object[] z(Object[] objArr, int i2, Object[][] objArr2) {
        f1 f1Var = new f1(objArr2);
        int i3 = i2 >> 5;
        int i4 = this.d;
        Object[] objArrY = i3 < (1 << i4) ? y(objArr, i2, i4, f1Var) : r(objArr);
        while (f1Var.hasNext()) {
            this.d += 5;
            objArrY = u(objArrY);
            int i5 = this.d;
            y(objArrY, 1 << i5, i5, f1Var);
        }
        return objArrY;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iL = L();
        if (iL < 32) {
            Object[] objArrR = r(this.g);
            objArrR[iL] = obj;
            this.g = objArrR;
            this.f119h = size() + 1;
        } else {
            A(this.f, this.g, u(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iL = L();
        Iterator it = collection.iterator();
        if (32 - iL >= collection.size()) {
            Object[] objArrR = r(this.g);
            j(objArrR, iL, it);
            this.g = objArrR;
            this.f119h = collection.size() + size();
            return true;
        }
        int size = ((collection.size() + iL) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrR2 = r(this.g);
        j(objArrR2, iL, it);
        objArr[0] = objArrR2;
        for (int i2 = 1; i2 < size; i2++) {
            Object[] objArrT = t();
            j(objArrT, 0, it);
            objArr[i2] = objArrT;
        }
        this.f = z(this.f, I(), objArr);
        Object[] objArrT2 = t();
        j(objArrT2, 0, it);
        this.g = objArrT2;
        this.f119h = collection.size() + size();
        return true;
    }
}

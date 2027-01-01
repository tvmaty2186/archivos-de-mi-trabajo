package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class iy extends b2 {

    @NotNull
    public static final hy d = new hy(null);
    public static final Object[] e = new Object[0];
    public int a;
    public Object[] b;
    public int c;

    public iy(int i2) {
        this.b = new Object[1000];
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        e1 e1Var = i1.Companion;
        int size = size();
        e1Var.getClass();
        e1.c(i2, size);
        if (i2 == size()) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        registerModification();
        c(size() + 1);
        int iJ = j(this.a + i2);
        if (i2 < ((size() + 1) >> 1)) {
            if (iJ == 0) {
                Object[] objArr = this.b;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iJ - 1;
            }
            int length2 = this.a;
            if (length2 == 0) {
                Object[] objArr2 = this.b;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i3 = length2 - 1;
            int i4 = this.a;
            Object[] objArr3 = this.b;
            if (length >= i4) {
                objArr3[i3] = objArr3[i4];
                lz.g(objArr3, i4, objArr3, i4 + 1, length + 1);
            } else {
                lz.g(objArr3, i4 - 1, objArr3, i4, objArr3.length);
                Object[] objArr4 = this.b;
                objArr4[objArr4.length - 1] = objArr4[0];
                lz.g(objArr4, 0, objArr4, 1, length + 1);
            }
            this.b[length] = obj;
            this.a = i3;
        } else {
            int iJ2 = j(size() + this.a);
            Object[] objArr5 = this.b;
            if (iJ < iJ2) {
                lz.g(objArr5, iJ + 1, objArr5, iJ, iJ2);
            } else {
                lz.g(objArr5, 1, objArr5, 0, iJ2);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                lz.g(objArr6, iJ + 1, objArr6, iJ, objArr6.length - 1);
            }
            this.b[iJ] = obj;
        }
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        e1 e1Var = i1.Companion;
        int size = size();
        e1Var.getClass();
        e1.c(i2, size);
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == size()) {
            return addAll(collection);
        }
        registerModification();
        c(collection.size() + size());
        int iJ = j(size() + this.a);
        int iJ2 = j(this.a + i2);
        int size2 = collection.size();
        if (i2 >= ((size() + 1) >> 1)) {
            int i3 = iJ2 + size2;
            Object[] objArr = this.b;
            if (iJ2 < iJ) {
                int i4 = size2 + iJ;
                if (i4 <= objArr.length) {
                    lz.g(objArr, i3, objArr, iJ2, iJ);
                } else if (i3 >= objArr.length) {
                    lz.g(objArr, i3 - objArr.length, objArr, iJ2, iJ);
                } else {
                    int length = iJ - (i4 - objArr.length);
                    lz.g(objArr, 0, objArr, length, iJ);
                    Object[] objArr2 = this.b;
                    lz.g(objArr2, i3, objArr2, iJ2, length);
                }
            } else {
                lz.g(objArr, size2, objArr, 0, iJ);
                Object[] objArr3 = this.b;
                if (i3 >= objArr3.length) {
                    lz.g(objArr3, i3 - objArr3.length, objArr3, iJ2, objArr3.length);
                } else {
                    lz.g(objArr3, 0, objArr3, objArr3.length - size2, objArr3.length);
                    Object[] objArr4 = this.b;
                    lz.g(objArr4, i3, objArr4, iJ2, objArr4.length - size2);
                }
            }
            b(iJ2, collection);
            return true;
        }
        int i5 = this.a;
        int length2 = i5 - size2;
        Object[] objArr5 = this.b;
        if (iJ2 < i5) {
            lz.g(objArr5, length2, objArr5, i5, objArr5.length);
            Object[] objArr6 = this.b;
            if (size2 >= iJ2) {
                lz.g(objArr6, objArr6.length - size2, objArr6, 0, iJ2);
            } else {
                lz.g(objArr6, objArr6.length - size2, objArr6, 0, size2);
                Object[] objArr7 = this.b;
                lz.g(objArr7, 0, objArr7, size2, iJ2);
            }
        } else if (length2 >= 0) {
            lz.g(objArr5, length2, objArr5, i5, iJ2);
        } else {
            length2 += objArr5.length;
            int i6 = iJ2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                lz.g(objArr5, length2, objArr5, i5, iJ2);
            } else {
                lz.g(objArr5, length2, objArr5, i5, i5 + length3);
                Object[] objArr8 = this.b;
                lz.g(objArr8, 0, objArr8, this.a + length3, iJ2);
            }
        }
        this.a = length2;
        b(f(iJ2 - size2), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        registerModification();
        c(size() + 1);
        int length = this.a;
        if (length == 0) {
            Object[] objArr = this.b;
            objArr.getClass();
            length = objArr.length;
        }
        int i2 = length - 1;
        this.a = i2;
        this.b[i2] = obj;
        this.c = size() + 1;
    }

    public final void addLast(Object obj) {
        registerModification();
        c(size() + 1);
        this.b[j(size() + this.a)] = obj;
        this.c = size() + 1;
    }

    public final void b(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.b.length;
        while (i2 < length && it.hasNext()) {
            this.b[i2] = it.next();
            i2++;
        }
        int i3 = this.a;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.b[i4] = it.next();
        }
        this.c = collection.size() + size();
    }

    public final void c(int i2) {
        if (i2 < 0) {
            j2b.h("Deque is too big.");
            return;
        }
        Object[] objArr = this.b;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == e) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.b = new Object[i2];
            return;
        }
        e1 e1Var = i1.Companion;
        int length = objArr.length;
        e1Var.getClass();
        Object[] objArr2 = new Object[e1.e(length, i2)];
        Object[] objArr3 = this.b;
        lz.g(objArr3, 0, objArr2, this.a, objArr3.length);
        Object[] objArr4 = this.b;
        int length2 = objArr4.length;
        int i3 = this.a;
        lz.g(objArr4, length2 - i3, objArr2, 0, i3);
        this.a = 0;
        this.b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            registerModification();
            i(this.a, j(size() + this.a));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int e(int i2) {
        Object[] objArr = this.b;
        objArr.getClass();
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public final int f(int i2) {
        return i2 < 0 ? i2 + this.b.length : i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        e1 e1Var = i1.Companion;
        int size = size();
        e1Var.getClass();
        e1.b(i2, size);
        return this.b[j(this.a + i2)];
    }

    @Override // defpackage.b2
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.c;
    }

    public final void i(int i2, int i3) {
        Object[] objArr = this.b;
        if (i2 < i3) {
            lz.m(i2, i3, null, objArr);
        } else {
            lz.m(i2, objArr.length, null, objArr);
            lz.m(0, i3, null, this.b);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iJ = j(size() + this.a);
        int length = this.a;
        if (length < iJ) {
            while (length < iJ) {
                if (Intrinsics.b(obj, this.b[length])) {
                    i2 = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.a) < iJ) {
            return -1;
        }
        int length2 = this.b.length;
        while (true) {
            if (length >= length2) {
                for (int i3 = 0; i3 < iJ; i3++) {
                    if (Intrinsics.b(obj, this.b[i3])) {
                        length = i3 + this.b.length;
                        i2 = this.a;
                        break;
                    }
                }
                return -1;
            }
            if (Intrinsics.b(obj, this.b[length])) {
                i2 = this.a;
                break;
            }
            length++;
        }
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(int i2) {
        Object[] objArr = this.b;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i2;
        int iJ = j(size() + this.a);
        int i3 = this.a;
        if (i3 < iJ) {
            length = iJ - 1;
            if (i3 <= length) {
                while (!Intrinsics.b(obj, this.b[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i2 = this.a;
                return length - i2;
            }
            return -1;
        }
        if (!isEmpty() && this.a >= iJ) {
            do {
                iJ--;
                objArr = this.b;
                if (-1 >= iJ) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i4 = this.a;
                    if (i4 <= length) {
                        while (!Intrinsics.b(obj, this.b[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i2 = this.a;
                    }
                }
                return length - i2;
            } while (!Intrinsics.b(obj, objArr[iJ]));
            length = iJ + this.b.length;
            i2 = this.a;
            return length - i2;
        }
        return -1;
    }

    public final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iJ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iJ2 = j(size() + this.a);
            int i2 = this.a;
            if (i2 < iJ2) {
                iJ = i2;
                while (true) {
                    objArr = this.b;
                    if (i2 >= iJ2) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.b[iJ] = obj;
                        iJ++;
                    }
                    i2++;
                }
                lz.m(iJ, iJ2, null, objArr);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.b[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                iJ = j(i3);
                for (int i4 = 0; i4 < iJ2; i4++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.b[iJ] = obj3;
                        iJ = e(iJ);
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = f(iJ - this.a);
            }
        }
        return z;
    }

    @Override // defpackage.b2
    public final Object removeAt(int i2) {
        e1 e1Var = i1.Companion;
        int size = size();
        e1Var.getClass();
        e1.b(i2, size);
        if (i2 == size() - 1) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        registerModification();
        int iJ = j(this.a + i2);
        Object obj = this.b[iJ];
        int size2 = size() >> 1;
        int i3 = this.a;
        if (i2 < size2) {
            Object[] objArr = this.b;
            if (iJ >= i3) {
                lz.g(objArr, i3 + 1, objArr, i3, iJ);
            } else {
                lz.g(objArr, 1, objArr, 0, iJ);
                Object[] objArr2 = this.b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.a;
                lz.g(objArr2, i4 + 1, objArr2, i4, objArr2.length - 1);
            }
            Object[] objArr3 = this.b;
            int i5 = this.a;
            objArr3[i5] = null;
            this.a = e(i5);
        } else {
            int iJ2 = j((size() - 1) + i3);
            Object[] objArr4 = this.b;
            if (iJ <= iJ2) {
                lz.g(objArr4, iJ, objArr4, iJ + 1, iJ2 + 1);
            } else {
                lz.g(objArr4, iJ, objArr4, iJ + 1, objArr4.length);
                Object[] objArr5 = this.b;
                objArr5[objArr5.length - 1] = objArr5[0];
                lz.g(objArr5, 0, objArr5, 1, iJ2 + 1);
            }
            this.b[iJ2] = null;
        }
        this.c = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            qh1.d("ArrayDeque is empty.");
            return null;
        }
        registerModification();
        Object[] objArr = this.b;
        int i2 = this.a;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.a = e(i2);
        this.c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            qh1.d("ArrayDeque is empty.");
            return null;
        }
        registerModification();
        int iJ = j((size() - 1) + this.a);
        Object[] objArr = this.b;
        Object obj = objArr[iJ];
        objArr[iJ] = null;
        this.c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        e1 e1Var = i1.Companion;
        int size = size();
        e1Var.getClass();
        e1.d(i2, i3, size);
        int i4 = i3 - i2;
        if (i4 == 0) {
            return;
        }
        if (i4 == size()) {
            clear();
            return;
        }
        if (i4 == 1) {
            removeAt(i2);
            return;
        }
        registerModification();
        int size2 = size() - i3;
        int i5 = this.a;
        if (i2 < size2) {
            int iJ = j((i2 - 1) + i5);
            int iJ2 = j(this.a + (i3 - 1));
            while (i2 > 0) {
                int i6 = iJ + 1;
                int iMin = Math.min(i2, Math.min(i6, iJ2 + 1));
                Object[] objArr = this.b;
                int i7 = iJ2 - iMin;
                int i8 = iJ - iMin;
                lz.g(objArr, i7 + 1, objArr, i8 + 1, i6);
                iJ = f(i8);
                iJ2 = f(i7);
                i2 -= iMin;
            }
            int iJ3 = j(this.a + i4);
            i(this.a, iJ3);
            this.a = iJ3;
        } else {
            int iJ4 = j(i5 + i3);
            int iJ5 = j(this.a + i2);
            int size3 = size();
            while (true) {
                size3 -= i3;
                if (size3 <= 0) {
                    break;
                }
                Object[] objArr2 = this.b;
                i3 = Math.min(size3, Math.min(objArr2.length - iJ4, objArr2.length - iJ5));
                Object[] objArr3 = this.b;
                int i9 = iJ4 + i3;
                lz.g(objArr3, iJ5, objArr3, iJ4, i9);
                iJ4 = j(i9);
                iJ5 = j(iJ5 + i3);
            }
            int iJ6 = j(size() + this.a);
            i(f(iJ6 - i4), iJ6);
        }
        this.c = size() - i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iJ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iJ2 = j(size() + this.a);
            int i2 = this.a;
            if (i2 < iJ2) {
                iJ = i2;
                while (true) {
                    objArr = this.b;
                    if (i2 >= iJ2) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        this.b[iJ] = obj;
                        iJ++;
                    } else {
                        z = true;
                    }
                    i2++;
                }
                lz.m(iJ, iJ2, null, objArr);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        this.b[i3] = obj2;
                        i3++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                iJ = j(i3);
                for (int i4 = 0; i4 < iJ2; i4++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        this.b[iJ] = obj3;
                        iJ = e(iJ);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = f(iJ - this.a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        e1 e1Var = i1.Companion;
        int size = size();
        e1Var.getClass();
        e1.b(i2, size);
        int iJ = j(this.a + i2);
        Object[] objArr = this.b;
        Object obj2 = objArr[iJ];
        objArr[iJ] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        if (objArr.length < size()) {
            objArr = iz.a(size(), objArr);
        }
        int iJ = j(size() + this.a);
        int i2 = this.a;
        if (i2 < iJ) {
            lz.i(this.b, i2, objArr, iJ, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.b;
            lz.g(objArr2, 0, objArr, this.a, objArr2.length);
            Object[] objArr3 = this.b;
            lz.g(objArr3, objArr3.length - this.a, objArr, 0, iJ);
        }
        int size = size();
        if (size < objArr.length) {
            objArr[size] = null;
        }
        return objArr;
    }

    public iy() {
        this.b = e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        registerModification();
        c(collection.size() + size());
        b(j(size() + this.a), collection);
        return true;
    }
}

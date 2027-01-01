package com.google.common.collect;

import defpackage.d12;
import defpackage.dv9;
import defpackage.hya;
import defpackage.l8c;
import defpackage.qhc;
import defpackage.xz8;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    public transient Object a;
    public transient int[] b;
    public transient int c;
    public transient int d;
    transient Object[] elements;

    public CompactHashSet() {
        init(3);
    }

    public static Object access$100(CompactHashSet compactHashSet, int i2) {
        return compactHashSet.i()[i2];
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i2) {
        return new CompactHashSet<>(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i2 = objectInputStream.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException(dv9.h("Invalid size: ", i2));
        }
        init(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        int iMin;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(e);
        }
        int[] iArrJ = j();
        Object[] objArrI = i();
        int i2 = this.d;
        int i3 = i2 + 1;
        int iW = l8c.w(e);
        int iG = g();
        int i4 = iW & iG;
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int iW2 = qhc.W(i4, obj);
        if (iW2 != 0) {
            int i5 = ~iG;
            int i6 = iW & i5;
            int i7 = 0;
            while (true) {
                int i8 = iW2 - 1;
                int i9 = iArrJ[i8];
                if ((i9 & i5) == i6 && hya.y(e, objArrI[i8])) {
                    return false;
                }
                int i10 = i9 & iG;
                i7++;
                if (i10 == 0) {
                    if (i7 < 9) {
                        if (i3 <= iG) {
                            iArrJ[i8] = qhc.H(i9, i3, iG);
                            break;
                        }
                        iG = l(iG, qhc.J(iG), iW, i2);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().add(e);
                }
                iW2 = i10;
            }
        } else if (i3 > iG) {
            iG = l(iG, qhc.J(iG), iW, i2);
        } else {
            Object obj2 = this.a;
            Objects.requireNonNull(obj2);
            qhc.X(i4, i3, obj2);
        }
        int length = j().length;
        if (i3 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
        insertEntry(i2, e, iW, iG);
        this.d = i3;
        incrementModCount();
        return true;
    }

    public int adjustAfterRemove(int i2, int i3) {
        return i2 - 1;
    }

    public int allocArrays() {
        xz8.s("Arrays already allocated", needsAllocArrays());
        int i2 = this.c;
        int iY = qhc.Y(i2);
        this.a = qhc.u(iY);
        this.c = qhc.H(this.c, 32 - Integer.numberOfLeadingZeros(iY - 1), 31);
        this.b = new int[i2];
        this.elements = new Object[i2];
        return i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.c = com.google.common.primitives.a.c(size(), 3);
            setDelegateOrNull.clear();
            this.a = null;
            this.d = 0;
            return;
        }
        Arrays.fill(i(), 0, this.d, (Object) null);
        Object obj = this.a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(j(), 0, this.d, 0);
        this.d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iW = l8c.w(obj);
        int iG = g();
        Object obj2 = this.a;
        Objects.requireNonNull(obj2);
        int iW2 = qhc.W(iW & iG, obj2);
        if (iW2 == 0) {
            return false;
        }
        int i2 = ~iG;
        int i3 = iW & i2;
        do {
            int i4 = iW2 - 1;
            int i5 = j()[i4];
            if ((i5 & i2) == i3 && hya.y(obj, i()[i4])) {
                return true;
            }
            iW2 = i5 & iG;
        } while (iW2 != 0);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Set<E> convertToHashFloodingResistantImplementation() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(g() + 1, 1.0f);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            linkedHashSet.add(i()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.a = linkedHashSet;
        this.b = null;
        this.elements = null;
        incrementModCount();
        return linkedHashSet;
    }

    public Set<E> delegateOrNull() {
        Object obj = this.a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public final int g() {
        return (1 << (this.c & 31)) - 1;
    }

    public int getSuccessor(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.d) {
            return i3;
        }
        return -1;
    }

    public final Object[] i() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public void incrementModCount() {
        this.c += 32;
    }

    public void init(int i2) {
        xz8.j(i2 >= 0, "Expected size must be >= 0");
        this.c = com.google.common.primitives.a.c(i2, 1);
    }

    public void insertEntry(int i2, E e, int i3, int i4) {
        j()[i2] = qhc.H(i3, 0, i4);
        i()[i2] = e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new c0(this);
    }

    public final int[] j() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int l(int i2, int i3, int i4, int i5) {
        Object objU = qhc.u(i3);
        int i6 = i3 - 1;
        if (i5 != 0) {
            qhc.X(i4 & i6, i5 + 1, objU);
        }
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int[] iArrJ = j();
        for (int i7 = 0; i7 <= i2; i7++) {
            int iW = qhc.W(i7, obj);
            while (iW != 0) {
                int i8 = iW - 1;
                int i9 = iArrJ[i8];
                int i10 = ((~i2) & i9) | i7;
                int i11 = i10 & i6;
                int iW2 = qhc.W(i11, objU);
                qhc.X(i11, iW, objU);
                iArrJ[i8] = qhc.H(i10, iW2, i6);
                iW = i9 & i2;
            }
        }
        this.a = objU;
        this.c = qhc.H(this.c, 32 - Integer.numberOfLeadingZeros(i6), 31);
        return i6;
    }

    public void moveLastEntry(int i2, int i3) {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int[] iArrJ = j();
        Object[] objArrI = i();
        int size = size();
        int i4 = size - 1;
        if (i2 >= i4) {
            objArrI[i2] = null;
            iArrJ[i2] = 0;
            return;
        }
        Object obj2 = objArrI[i4];
        objArrI[i2] = obj2;
        objArrI[i4] = null;
        iArrJ[i2] = iArrJ[i4];
        iArrJ[i4] = 0;
        int iW = l8c.w(obj2) & i3;
        int iW2 = qhc.W(iW, obj);
        if (iW2 == size) {
            qhc.X(iW, i2 + 1, obj);
            return;
        }
        while (true) {
            int i5 = iW2 - 1;
            int i6 = iArrJ[i5];
            int i7 = i6 & i3;
            if (i7 == size) {
                iArrJ[i5] = qhc.H(i6, i2 + 1, i3);
                return;
            }
            iW2 = i7;
        }
    }

    public boolean needsAllocArrays() {
        return this.a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int iG = g();
        Object obj2 = this.a;
        Objects.requireNonNull(obj2);
        int iO = qhc.O(obj, null, iG, obj2, j(), i(), null);
        if (iO == -1) {
            return false;
        }
        moveLastEntry(iO, iG);
        this.d--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i2) {
        this.b = Arrays.copyOf(j(), i2);
        this.elements = Arrays.copyOf(i(), i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        Object[] objArrI = i();
        int i2 = this.d;
        xz8.q(0, i2, objArrI.length);
        if (tArr.length < i2) {
            tArr = (T[]) d12.M(i2, tArr);
        } else if (tArr.length > i2) {
            tArr[i2] = null;
        }
        System.arraycopy(objArrI, 0, tArr, 0, i2);
        return tArr;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(size(), 1.0f);
            linkedHashSet.addAll(setDelegateOrNull);
            this.a = linkedHashSet;
            return;
        }
        int i2 = this.d;
        if (i2 < j().length) {
            resizeEntries(i2);
        }
        int iY = qhc.Y(i2);
        int iG = g();
        if (iY < iG) {
            l(iG, iY, 0, 0);
        }
    }

    public CompactHashSet(int i2) {
        init(i2);
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(i(), this.d);
    }
}

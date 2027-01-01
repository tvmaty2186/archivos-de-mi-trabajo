package com.google.common.collect;

import defpackage.d12;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class CompactLinkedHashSet<E> extends CompactHashSet<E> {
    public transient int[] e;
    public transient int[] f;
    public transient int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f1086h;

    public CompactLinkedHashSet() {
    }

    public static <E> CompactLinkedHashSet<E> create(Collection<? extends E> collection) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactLinkedHashSetCreateWithExpectedSize.addAll(collection);
        return compactLinkedHashSetCreateWithExpectedSize;
    }

    public static <E> CompactLinkedHashSet<E> createWithExpectedSize(int i2) {
        return new CompactLinkedHashSet<>(i2);
    }

    @Override // com.google.common.collect.CompactHashSet
    public int adjustAfterRemove(int i2, int i3) {
        return i2 >= size() ? i3 : i2;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.e = new int[iAllocArrays];
        this.f = new int[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.g = -2;
        this.f1086h = -2;
        int[] iArr = this.e;
        if (iArr != null && this.f != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashSet
    public Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> setConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.e = null;
        this.f = null;
        return setConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int firstEntryIndex() {
        return this.g;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int getSuccessor(int i2) {
        int[] iArr = this.f;
        Objects.requireNonNull(iArr);
        return iArr[i2] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void init(int i2) {
        super.init(i2);
        this.g = -2;
        this.f1086h = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void insertEntry(int i2, E e, int i3, int i4) {
        super.insertEntry(i2, e, i3, i4);
        m(this.f1086h, i2);
        m(i2, -2);
    }

    public final void m(int i2, int i3) {
        if (i2 == -2) {
            this.g = i3;
        } else {
            int[] iArr = this.f;
            Objects.requireNonNull(iArr);
            iArr[i2] = i3 + 1;
        }
        if (i3 == -2) {
            this.f1086h = i2;
            return;
        }
        int[] iArr2 = this.e;
        Objects.requireNonNull(iArr2);
        iArr2[i3] = i2 + 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void moveLastEntry(int i2, int i3) {
        int size = size() - 1;
        super.moveLastEntry(i2, i3);
        int[] iArr = this.e;
        Objects.requireNonNull(iArr);
        m(iArr[i2] - 1, getSuccessor(i2));
        if (i2 < size) {
            int[] iArr2 = this.e;
            Objects.requireNonNull(iArr2);
            m(iArr2[size] - 1, i2);
            m(i2, getSuccessor(size));
        }
        int[] iArr3 = this.e;
        Objects.requireNonNull(iArr3);
        iArr3[size] = 0;
        int[] iArr4 = this.f;
        Objects.requireNonNull(iArr4);
        iArr4[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void resizeEntries(int i2) {
        super.resizeEntries(i2);
        int[] iArr = this.e;
        Objects.requireNonNull(iArr);
        this.e = Arrays.copyOf(iArr, i2);
        int[] iArr2 = this.f;
        Objects.requireNonNull(iArr2);
        this.f = Arrays.copyOf(iArr2, i2);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) d12.M(size, tArr);
        }
        Iterator<E> it = iterator();
        int i2 = 0;
        while (it.hasNext()) {
            tArr[i2] = it.next();
            i2++;
        }
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    public CompactLinkedHashSet(int i2) {
        super(i2);
    }

    public static <E> CompactLinkedHashSet<E> create() {
        return new CompactLinkedHashSet<>();
    }

    @SafeVarargs
    public static <E> CompactLinkedHashSet<E> create(E... eArr) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactLinkedHashSetCreateWithExpectedSize, eArr);
        return compactLinkedHashSetCreateWithExpectedSize;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        Object[] objArr = new Object[size()];
        Iterator<E> it = iterator();
        int i2 = 0;
        while (it.hasNext()) {
            objArr[i2] = it.next();
            i2++;
        }
        return objArr;
    }
}

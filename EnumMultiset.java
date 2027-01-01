package com.google.common.collect;

import defpackage.d94;
import defpackage.ea3;
import defpackage.l55;
import defpackage.rv;
import defpackage.wq6;
import defpackage.xz8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumMultiset<E extends Enum<E>> extends defpackage.z1 implements Serializable {
    private static final long serialVersionUID = 0;
    private transient int[] counts;
    private transient int distinctElements;
    private transient E[] enumConstants;
    private transient long size;
    private transient Class<E> type;

    private EnumMultiset(Class<E> cls) {
        this.type = cls;
        xz8.i(cls.isEnum());
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
    }

    public static /* synthetic */ int access$210(EnumMultiset enumMultiset) {
        int i2 = enumMultiset.distinctElements;
        enumMultiset.distinctElements = i2 - 1;
        return i2;
    }

    public static /* synthetic */ long access$322(EnumMultiset enumMultiset, long j) {
        long j2 = enumMultiset.size - j;
        enumMultiset.size = j2;
        return j2;
    }

    private void checkIsE(Object obj) {
        obj.getClass();
        if (isActuallyE(obj)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.type + " but got " + obj);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        xz8.j(it.hasNext(), "EnumMultiset constructor passed empty Iterable");
        EnumMultiset<E> enumMultiset = new EnumMultiset<>(it.next().getDeclaringClass());
        l55.o(iterable, enumMultiset);
        return enumMultiset;
    }

    private boolean isActuallyE(Object obj) {
        if (obj instanceof Enum) {
            Enum r4 = (Enum) obj;
            int iOrdinal = r4.ordinal();
            E[] eArr = this.enumConstants;
            if (iOrdinal < eArr.length && eArr[iOrdinal] == r4) {
                return true;
            }
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Class<E> cls = (Class) object;
        this.type = cls;
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
        d94.L(this, objectInputStream, objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.type);
        d94.c0(this, objectOutputStream);
    }

    @Override // defpackage.z1, defpackage.xq6
    public int add(E e, int i2) {
        checkIsE(e);
        rv.k(i2, "occurrences");
        if (i2 == 0) {
            return count(e);
        }
        int iOrdinal = e.ordinal();
        int i3 = this.counts[iOrdinal];
        long j = i2;
        long j2 = ((long) i3) + j;
        xz8.h(j2, "too many occurrences: %s", j2 <= 2147483647L);
        this.counts[iOrdinal] = (int) j2;
        if (i3 == 0) {
            this.distinctElements++;
        }
        this.size += j;
        return i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.counts, 0);
        this.size = 0L;
        this.distinctElements = 0;
    }

    @Override // defpackage.z1, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // defpackage.xq6
    public int count(Object obj) {
        if (obj == null || !isActuallyE(obj)) {
            return 0;
        }
        return this.counts[((Enum) obj).ordinal()];
    }

    @Override // defpackage.z1
    public int distinctElements() {
        return this.distinctElements;
    }

    @Override // defpackage.z1
    public Iterator<E> elementIterator() {
        return new ea3(this, 0);
    }

    @Override // defpackage.z1, defpackage.xq6
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // defpackage.z1
    public Iterator<wq6> entryIterator() {
        return new ea3(this, 1);
    }

    @Override // defpackage.z1, defpackage.xq6
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // defpackage.z1, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return a2.i(this);
    }

    @Override // defpackage.xq6
    public int remove(Object obj, int i2) {
        if (obj != null && isActuallyE(obj)) {
            Enum r1 = (Enum) obj;
            rv.k(i2, "occurrences");
            if (i2 == 0) {
                return count(obj);
            }
            int iOrdinal = r1.ordinal();
            int[] iArr = this.counts;
            int i3 = iArr[iOrdinal];
            if (i3 != 0) {
                if (i3 > i2) {
                    iArr[iOrdinal] = i3 - i2;
                    this.size -= (long) i2;
                    return i3;
                }
                iArr[iOrdinal] = 0;
                this.distinctElements--;
                this.size -= (long) i3;
                return i3;
            }
        }
        return 0;
    }

    @Override // defpackage.z1, defpackage.xq6
    public int setCount(E e, int i2) {
        checkIsE(e);
        rv.k(i2, "count");
        int iOrdinal = e.ordinal();
        int[] iArr = this.counts;
        int i3 = iArr[iOrdinal];
        iArr[iOrdinal] = i2;
        this.size += (long) (i2 - i3);
        if (i3 == 0 && i2 > 0) {
            this.distinctElements++;
            return i3;
        }
        if (i3 > 0 && i2 == 0) {
            this.distinctElements--;
        }
        return i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return com.google.common.primitives.a.e(this.size);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Class<E> cls) {
        return new EnumMultiset<>(cls);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable, Class<E> cls) {
        EnumMultiset<E> enumMultisetCreate = create(cls);
        l55.o(iterable, enumMultisetCreate);
        return enumMultisetCreate;
    }

    @Override // defpackage.z1, defpackage.xq6
    public /* bridge */ /* synthetic */ boolean setCount(Object obj, int i2, int i3) {
        return super.setCount(obj, i2, i3);
    }
}

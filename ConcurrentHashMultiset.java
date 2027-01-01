package com.google.common.collect;

import defpackage.im1;
import defpackage.jl5;
import defpackage.jm1;
import defpackage.km1;
import defpackage.l55;
import defpackage.lm1;
import defpackage.qhc;
import defpackage.rv;
import defpackage.sa2;
import defpackage.wq6;
import defpackage.xz8;
import defpackage.zg0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ConcurrentHashMultiset<E> extends defpackage.z1 implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient ConcurrentMap<E, AtomicInteger> countMap;

    public ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        xz8.k(concurrentMap.isEmpty(), "the backing map (%s) must be empty", concurrentMap);
        this.countMap = concurrentMap;
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset<>(new ConcurrentHashMap());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        lm1.a.j(this, (ConcurrentMap) object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<E> snapshot() {
        int size = size();
        rv.k(size, "arraySize");
        ArrayList arrayList = new ArrayList(com.google.common.primitives.a.e(((long) size) + 5 + ((long) (size / 10))));
        for (wq6 wq6Var : entrySet()) {
            Object element = wq6Var.getElement();
            for (int count = wq6Var.getCount(); count > 0; count--) {
                arrayList.add(element);
            }
        }
        return arrayList;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.countMap);
    }

    @Override // defpackage.z1, defpackage.xq6
    public int add(E e, int i2) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i3;
        AtomicInteger atomicInteger;
        e.getClass();
        if (i2 == 0) {
            return count(e);
        }
        rv.n(i2, "occurrences");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) qhc.Q(e, this.countMap);
            if (atomicIntegerPutIfAbsent == null && (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(e, new AtomicInteger(i2))) == null) {
                return 0;
            }
            do {
                i3 = atomicIntegerPutIfAbsent.get();
                if (i3 == 0) {
                    atomicInteger = new AtomicInteger(i2);
                    if (this.countMap.putIfAbsent(e, atomicInteger) == null) {
                        break;
                    }
                } else {
                    try {
                    } catch (ArithmeticException unused) {
                        zg0.p(jl5.e(i2, i3, "Overflow adding ", " occurrences to a count of "));
                        return 0;
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i3, sa2.f(i3, i2)));
            return i3;
        } while (!this.countMap.replace(e, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.countMap.clear();
    }

    @Override // defpackage.z1, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // defpackage.xq6
    public int count(Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) qhc.Q(obj, this.countMap);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // defpackage.z1
    public Set<E> createElementSet() {
        return new im1(this.countMap.keySet(), 0);
    }

    @Override // defpackage.z1
    @Deprecated
    public Set<wq6> createEntrySet() {
        return new km1(this);
    }

    @Override // defpackage.z1
    public int distinctElements() {
        return this.countMap.size();
    }

    @Override // defpackage.z1
    public Iterator<E> elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.z1, defpackage.xq6
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // defpackage.z1
    public Iterator<wq6> entryIterator() {
        return new jm1(this, new d0(this));
    }

    @Override // defpackage.z1, defpackage.xq6
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // defpackage.z1, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return a2.i(this);
    }

    @Override // defpackage.xq6
    public int remove(Object obj, int i2) {
        int i3;
        int iMax;
        if (i2 == 0) {
            return count(obj);
        }
        rv.n(i2, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) qhc.Q(obj, this.countMap);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i3 = atomicInteger.get();
            if (i3 == 0) {
                return 0;
            }
            iMax = Math.max(0, i3 - i2);
        } while (!atomicInteger.compareAndSet(i3, iMax));
        if (iMax == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return i3;
    }

    public boolean removeExactly(Object obj, int i2) {
        int i3;
        int i4;
        if (i2 == 0) {
            return true;
        }
        rv.n(i2, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) qhc.Q(obj, this.countMap);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i3 = atomicInteger.get();
            if (i3 < i2) {
                return false;
            }
            i4 = i3 - i2;
        } while (!atomicInteger.compareAndSet(i3, i4));
        if (i4 == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return true;
    }

    @Override // defpackage.z1, defpackage.xq6
    public boolean setCount(E e, int i2, int i3) {
        e.getClass();
        rv.k(i2, "oldCount");
        rv.k(i3, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) qhc.Q(e, this.countMap);
        if (atomicInteger != null) {
            int i4 = atomicInteger.get();
            if (i4 != i2) {
                return false;
            }
            if (i4 == 0) {
                if (i3 == 0) {
                    this.countMap.remove(e, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(i3);
                if (this.countMap.putIfAbsent(e, atomicInteger2) != null && !this.countMap.replace(e, atomicInteger, atomicInteger2)) {
                    return false;
                }
            } else {
                if (!atomicInteger.compareAndSet(i4, i3)) {
                    return false;
                }
                if (i3 == 0) {
                    this.countMap.remove(e, atomicInteger);
                }
            }
        } else {
            if (i2 != 0) {
                return false;
            }
            if (i3 != 0 && this.countMap.putIfAbsent(e, new AtomicInteger(i3)) != null) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        Iterator<AtomicInteger> it = this.countMap.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += (long) it.next().get();
        }
        return com.google.common.primitives.a.e(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return snapshot().toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) snapshot().toArray(tArr);
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> iterable) {
        ConcurrentHashMultiset<E> concurrentHashMultisetCreate = create();
        l55.o(iterable, concurrentHashMultisetCreate);
        return concurrentHashMultisetCreate;
    }

    public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        return new ConcurrentHashMultiset<>(concurrentMap);
    }

    @Override // defpackage.z1, defpackage.xq6
    public int setCount(E e, int i2) {
        AtomicInteger atomicIntegerPutIfAbsent;
        AtomicInteger atomicInteger;
        e.getClass();
        rv.k(i2, "count");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) qhc.Q(e, this.countMap);
            if (atomicIntegerPutIfAbsent == null && (i2 == 0 || (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(e, new AtomicInteger(i2))) == null)) {
                return 0;
            }
            while (true) {
                int i3 = atomicIntegerPutIfAbsent.get();
                if (i3 == 0) {
                    break;
                }
                if (atomicIntegerPutIfAbsent.compareAndSet(i3, i2)) {
                    if (i2 == 0) {
                        this.countMap.remove(e, atomicIntegerPutIfAbsent);
                    }
                    return i3;
                }
            }
            if (i2 == 0) {
                return 0;
            }
            atomicInteger = new AtomicInteger(i2);
            if (this.countMap.putIfAbsent(e, atomicInteger) == null) {
                return 0;
            }
        } while (!this.countMap.replace(e, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }
}

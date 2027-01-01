package com.google.common.collect;

import defpackage.fy3;
import defpackage.l55;
import defpackage.xg5;
import defpackage.xz8;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class EvictingQueue<E> extends fy3 implements Serializable {
    private static final long serialVersionUID = 0;
    private final Queue<E> delegate;
    final int maxSize;

    private EvictingQueue(int i2) {
        xz8.g(i2, "maxSize (%s) must >= 0", i2 >= 0);
        this.delegate = new ArrayDeque(i2);
        this.maxSize = i2;
    }

    public static <E> EvictingQueue<E> create(int i2) {
        return new EvictingQueue<>(i2);
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Queue
    public boolean add(E e) {
        e.getClass();
        if (this.maxSize == 0) {
            return true;
        }
        if (size() == this.maxSize) {
            this.delegate.remove();
        }
        this.delegate.add(e);
        return true;
    }

    @Override // defpackage.tx3, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size < this.maxSize) {
            return standardAddAll(collection);
        }
        clear();
        int i2 = size - this.maxSize;
        xz8.j(i2 >= 0, "number to skip cannot be negative");
        return l55.o(new xg5(collection, i2), this);
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        return add(e);
    }

    public int remainingCapacity() {
        return this.maxSize - size();
    }

    @Override // defpackage.tx3, java.util.Collection
    public Object[] toArray() {
        return super.toArray();
    }

    @Override // defpackage.tx3, defpackage.ey3
    public Queue<E> delegate() {
        return this.delegate;
    }
}

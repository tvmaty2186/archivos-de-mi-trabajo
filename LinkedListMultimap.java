package com.google.common.collect;

import defpackage.mq6;
import defpackage.nt5;
import defpackage.ot5;
import defpackage.pq6;
import defpackage.pt5;
import defpackage.pu5;
import defpackage.rq6;
import defpackage.st5;
import defpackage.te6;
import defpackage.tt5;
import defpackage.vt5;
import defpackage.xq6;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class LinkedListMultimap<K, V> extends defpackage.w1 implements pu5, Serializable {
    private static final long serialVersionUID = 0;
    private transient tt5 head;
    private transient Map<K, st5> keyToKeyList;
    private transient int modCount;
    private transient int size;
    private transient tt5 tail;

    private LinkedListMultimap(mq6 mq6Var) {
        this(mq6Var.keySet().size());
        putAll(mq6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public tt5 addNode(K k, V v, tt5 tt5Var) {
        tt5 tt5Var2 = new tt5(k, v);
        if (this.head == null) {
            this.tail = tt5Var2;
            this.head = tt5Var2;
            this.keyToKeyList.put(k, new st5(tt5Var2));
            this.modCount++;
        } else if (tt5Var == null) {
            tt5 tt5Var3 = this.tail;
            Objects.requireNonNull(tt5Var3);
            tt5Var3.c = tt5Var2;
            tt5Var2.d = this.tail;
            this.tail = tt5Var2;
            st5 st5Var = this.keyToKeyList.get(k);
            if (st5Var == null) {
                this.keyToKeyList.put(k, new st5(tt5Var2));
                this.modCount++;
            } else {
                st5Var.c++;
                tt5 tt5Var4 = st5Var.b;
                tt5Var4.e = tt5Var2;
                tt5Var2.f = tt5Var4;
                st5Var.b = tt5Var2;
            }
        } else {
            st5 st5Var2 = this.keyToKeyList.get(k);
            Objects.requireNonNull(st5Var2);
            st5Var2.c++;
            tt5Var2.d = tt5Var.d;
            tt5Var2.f = tt5Var.f;
            tt5Var2.c = tt5Var;
            tt5Var2.e = tt5Var;
            tt5 tt5Var5 = tt5Var.f;
            if (tt5Var5 == null) {
                st5Var2.a = tt5Var2;
            } else {
                tt5Var5.e = tt5Var2;
            }
            tt5 tt5Var6 = tt5Var.d;
            if (tt5Var6 == null) {
                this.head = tt5Var2;
            } else {
                tt5Var6.c = tt5Var2;
            }
            tt5Var.d = tt5Var2;
            tt5Var.f = tt5Var2;
        }
        this.size++;
        return tt5Var2;
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    private List<V> getCopy(K k) {
        return Collections.unmodifiableList(f1.b(new vt5(this, k)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int i2 = objectInputStream.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllNodes(K k) {
        te6.S(new vt5(this, k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNode(tt5 tt5Var) {
        tt5 tt5Var2 = tt5Var.d;
        Object obj = tt5Var.a;
        tt5 tt5Var3 = tt5Var.c;
        if (tt5Var2 != null) {
            tt5Var2.c = tt5Var3;
        } else {
            this.head = tt5Var3;
        }
        tt5 tt5Var4 = tt5Var.c;
        if (tt5Var4 != null) {
            tt5Var4.d = tt5Var2;
        } else {
            this.tail = tt5Var2;
        }
        if (tt5Var.f == null && tt5Var.e == null) {
            st5 st5VarRemove = this.keyToKeyList.remove(obj);
            Objects.requireNonNull(st5VarRemove);
            st5VarRemove.c = 0;
            this.modCount++;
        } else {
            st5 st5Var = this.keyToKeyList.get(obj);
            Objects.requireNonNull(st5Var);
            st5Var.c--;
            tt5 tt5Var5 = tt5Var.f;
            tt5 tt5Var6 = tt5Var.e;
            if (tt5Var5 == null) {
                Objects.requireNonNull(tt5Var6);
                st5Var.a = tt5Var6;
            } else {
                tt5Var5.e = tt5Var6;
            }
            tt5 tt5Var7 = tt5Var.e;
            tt5 tt5Var8 = tt5Var.f;
            if (tt5Var7 == null) {
                Objects.requireNonNull(tt5Var8);
                st5Var.b = tt5Var8;
            } else {
                tt5Var7.f = tt5Var8;
            }
        }
        this.size--;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // defpackage.w1, defpackage.mq6
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // defpackage.mq6
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    @Override // defpackage.w1, defpackage.mq6
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // defpackage.mq6
    public boolean containsKey(Object obj) {
        return this.keyToKeyList.containsKey(obj);
    }

    @Override // defpackage.w1
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // defpackage.w1
    public Map<K, Collection<V>> createAsMap() {
        return new pq6(this);
    }

    @Override // defpackage.w1
    public List<Map.Entry<K, V>> createEntries() {
        return new ot5(this, 0);
    }

    @Override // defpackage.w1
    public Set<K> createKeySet() {
        return new pt5(this);
    }

    @Override // defpackage.w1
    public xq6 createKeys() {
        return new rq6(this);
    }

    @Override // defpackage.w1
    public List<V> createValues() {
        return new ot5(this, 1);
    }

    @Override // defpackage.w1, defpackage.mq6
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // defpackage.w1
    public Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.w1
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.mq6
    public List<V> get(K k) {
        return new nt5(this, k);
    }

    @Override // defpackage.w1
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.w1, defpackage.mq6
    public boolean isEmpty() {
        return this.head == null;
    }

    @Override // defpackage.w1, defpackage.mq6
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // defpackage.w1
    public /* bridge */ /* synthetic */ xq6 keys() {
        return super.keys();
    }

    @Override // defpackage.mq6
    public boolean put(K k, V v) {
        addNode(k, v, null);
        return true;
    }

    @Override // defpackage.w1, defpackage.mq6
    public /* bridge */ /* synthetic */ boolean putAll(mq6 mq6Var) {
        return super.putAll(mq6Var);
    }

    @Override // defpackage.w1, defpackage.mq6
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mq6
    public List<V> removeAll(Object obj) {
        List<V> copy = getCopy(obj);
        removeAllNodes(obj);
        return copy;
    }

    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        List<V> copy = getCopy(k);
        vt5 vt5Var = new vt5(this, k);
        Iterator<? extends V> it = iterable.iterator();
        while (vt5Var.hasNext() && it.hasNext()) {
            vt5Var.next();
            vt5Var.set(it.next());
        }
        while (vt5Var.hasNext()) {
            vt5Var.next();
            vt5Var.remove();
        }
        while (it.hasNext()) {
            vt5Var.add(it.next());
        }
        return copy;
    }

    @Override // defpackage.mq6
    public int size() {
        return this.size;
    }

    @Override // defpackage.w1
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // defpackage.w1, defpackage.mq6
    public List<V> values() {
        return (List) super.values();
    }

    @Override // defpackage.w1
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i2) {
        return new LinkedListMultimap<>(i2);
    }

    public static <K, V> LinkedListMultimap<K, V> create(mq6 mq6Var) {
        return new LinkedListMultimap<>(mq6Var);
    }

    public LinkedListMultimap() {
        this(12);
    }

    private LinkedListMultimap(int i2) {
        this.keyToKeyList = CompactHashMap.createWithExpectedSize(i2);
    }
}

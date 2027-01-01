package com.google.common.collect;

import defpackage.cy3;
import defpackage.hya;
import defpackage.rj0;
import defpackage.xz8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractBiMap<K, V> extends cy3 implements rj0, Serializable {
    private static final long serialVersionUID = 0;
    private transient Map<K, V> delegate;
    private transient Set<Map.Entry<K, V>> entrySet;
    transient AbstractBiMap<V, K> inverse;
    private transient Set<K> keySet;
    private transient Set<V> valueSet;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Inverse<K, V> extends AbstractBiMap<K, V> {
        private static final long serialVersionUID = 0;

        public Inverse(Map<K, V> map, AbstractBiMap<V, K> abstractBiMap) {
            super(map, abstractBiMap, null);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            setInverse((AbstractBiMap) object);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(inverse());
        }

        @Override // com.google.common.collect.AbstractBiMap
        public K checkKey(K k) {
            return this.inverse.checkValue(k);
        }

        @Override // com.google.common.collect.AbstractBiMap
        public V checkValue(V v) {
            return this.inverse.checkKey(v);
        }

        @Override // com.google.common.collect.AbstractBiMap, defpackage.ey3
        public /* bridge */ /* synthetic */ Object delegate() {
            return super.delegate();
        }

        public Object readResolve() {
            return inverse().inverse();
        }

        @Override // com.google.common.collect.AbstractBiMap, defpackage.cy3, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    public AbstractBiMap(Map map, AbstractBiMap abstractBiMap, a aVar) {
        this.delegate = map;
        this.inverse = abstractBiMap;
    }

    public static Object access$200(AbstractBiMap abstractBiMap, Object obj) {
        V vRemove = abstractBiMap.delegate.remove(obj);
        ((AbstractBiMap) abstractBiMap.inverse).delegate.remove(vRemove);
        return vRemove;
    }

    public static void access$500(AbstractBiMap abstractBiMap, Object obj, boolean z, Object obj2, Object obj3) {
        if (z) {
            ((AbstractBiMap) abstractBiMap.inverse).delegate.remove(obj2);
        }
        ((AbstractBiMap) abstractBiMap.inverse).delegate.put(obj3, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(Object obj, Object obj2, boolean z) {
        checkKey(obj);
        checkValue(obj2);
        boolean zContainsKey = containsKey(obj);
        if (zContainsKey && hya.y(obj2, get(obj))) {
            return obj2;
        }
        if (z) {
            inverse().remove(obj2);
        } else {
            xz8.k(!containsValue(obj2), "value already present: %s", obj2);
        }
        V vPut = this.delegate.put(obj, obj2);
        if (zContainsKey) {
            this.inverse.delegate.remove(vPut);
        }
        this.inverse.delegate.put(obj2, obj);
        return vPut;
    }

    @Override // defpackage.cy3, java.util.Map
    public void clear() {
        this.delegate.clear();
        this.inverse.delegate.clear();
    }

    @Override // defpackage.cy3, java.util.Map
    public boolean containsValue(Object obj) {
        return this.inverse.containsKey(obj);
    }

    @Override // defpackage.cy3, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        c cVar = new c(this, 0);
        this.entrySet = cVar;
        return cVar;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        return new a(this, this.delegate.entrySet().iterator());
    }

    public V forcePut(K k, V v) {
        return (V) b(k, v, true);
    }

    @Override // defpackage.rj0
    public rj0 inverse() {
        return this.inverse;
    }

    @Override // defpackage.cy3, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        d dVar = new d(this);
        this.keySet = dVar;
        return dVar;
    }

    public AbstractBiMap<V, K> makeInverse(Map<V, K> map) {
        return new Inverse(map, this);
    }

    @Override // defpackage.cy3, java.util.Map
    public V put(K k, V v) {
        return (V) b(k, v, false);
    }

    @Override // defpackage.cy3, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // defpackage.cy3, java.util.Map
    public V remove(Object obj) {
        if (!containsKey(obj)) {
            return null;
        }
        V vRemove = this.delegate.remove(obj);
        this.inverse.delegate.remove(vRemove);
        return vRemove;
    }

    public void setDelegates(Map<K, V> map, Map<V, K> map2) {
        xz8.t(this.delegate == null);
        xz8.t(this.inverse == null);
        xz8.i(map.isEmpty());
        xz8.i(map2.isEmpty());
        xz8.i(map != map2);
        this.delegate = map;
        this.inverse = makeInverse(map2);
    }

    public void setInverse(AbstractBiMap<V, K> abstractBiMap) {
        this.inverse = abstractBiMap;
    }

    @Override // defpackage.cy3, java.util.Map
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        c cVar = new c(this, 1);
        this.valueSet = cVar;
        return cVar;
    }

    @Override // defpackage.ey3
    public Map<K, V> delegate() {
        return this.delegate;
    }

    public AbstractBiMap(Map<K, V> map, Map<V, K> map2) {
        setDelegates(map, map2);
    }

    public K checkKey(K k) {
        return k;
    }

    public V checkValue(V v) {
        return v;
    }
}

package com.google.common.collect;

import defpackage.k2a;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y implements Supplier {
    @Override // java.util.function.Supplier
    public final Object get() {
        final CompactLinkedHashMap compactLinkedHashMapCreateWithExpectedSize = CompactLinkedHashMap.createWithExpectedSize(8);
        final MultimapBuilder$LinkedHashSetSupplier multimapBuilder$LinkedHashSetSupplier = new MultimapBuilder$LinkedHashSetSupplier(2);
        return new AbstractSetMultimap<K, V>(compactLinkedHashMapCreateWithExpectedSize, multimapBuilder$LinkedHashSetSupplier) { // from class: com.google.common.collect.Multimaps$CustomSetMultimap
            private static final long serialVersionUID = 0;
            transient k2a factory;

            {
                multimapBuilder$LinkedHashSetSupplier.getClass();
                this.factory = multimapBuilder$LinkedHashSetSupplier;
            }

            private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
                objectInputStream.defaultReadObject();
                Object object = objectInputStream.readObject();
                Objects.requireNonNull(object);
                this.factory = (k2a) object;
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                setMap((Map) object2);
            }

            private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
                objectOutputStream.defaultWriteObject();
                objectOutputStream.writeObject(this.factory);
                objectOutputStream.writeObject(backingMap());
            }

            @Override // com.google.common.collect.AbstractMapBasedMultimap, defpackage.w1
            public Map<K, Collection<V>> createAsMap() {
                return createMaybeNavigableAsMap();
            }

            @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
            public Set<V> createCollection() {
                return (Set) this.factory.get();
            }

            @Override // com.google.common.collect.AbstractMapBasedMultimap, defpackage.w1
            public Set<K> createKeySet() {
                return createMaybeNavigableKeySet();
            }

            @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
            public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
                if (collection instanceof NavigableSet) {
                    return a2.l((NavigableSet) collection);
                }
                return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
            }

            @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
            public Collection<V> wrapCollection(K k, Collection<V> collection) {
                if (collection instanceof NavigableSet) {
                    return new s(this, k, (NavigableSet) collection, null);
                }
                return collection instanceof SortedSet ? new u(this, k, (SortedSet) collection, null) : new t(this, k, (Set) collection);
            }
        };
    }
}

package com.google.common.collect;

import defpackage.d12;
import defpackage.k2a;
import defpackage.pu5;
import defpackage.sa2;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z1 extends sa2 {
    public final /* synthetic */ d12 m;

    public z1(d12 d12Var) {
        this.m = d12Var;
    }

    public final pu5 X() {
        final Map mapP = this.m.p();
        final MultimapBuilder$ArrayListSupplier multimapBuilder$ArrayListSupplier = new MultimapBuilder$ArrayListSupplier(2);
        return new AbstractListMultimap<K, V>(mapP, multimapBuilder$ArrayListSupplier) { // from class: com.google.common.collect.Multimaps$CustomListMultimap
            private static final long serialVersionUID = 0;
            transient k2a factory;

            {
                multimapBuilder$ArrayListSupplier.getClass();
                this.factory = multimapBuilder$ArrayListSupplier;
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

            @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
            public List<V> createCollection() {
                return (List) this.factory.get();
            }

            @Override // com.google.common.collect.AbstractMapBasedMultimap, defpackage.w1
            public Set<K> createKeySet() {
                return createMaybeNavigableKeySet();
            }
        };
    }
}

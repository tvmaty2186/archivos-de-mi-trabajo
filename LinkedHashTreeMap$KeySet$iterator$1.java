package io.adjoe.joshi;

import defpackage.gha;
import kotlin.Metadata;

/* JADX INFO: Add missing generic type declarations: [K] */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0004\u0012\u00028\u00000\u0001R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002J\u000e\u0010\u0003\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"io/adjoe/joshi/LinkedHashTreeMap$KeySet$iterator$1", "Lio/adjoe/joshi/LinkedHashTreeMap$LinkedTreeMapIterator;", "Lio/adjoe/joshi/LinkedHashTreeMap;", "next", "()Ljava/lang/Object;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LinkedHashTreeMap$KeySet$iterator$1<K> extends LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<K> {
    public LinkedHashTreeMap$KeySet$iterator$1(LinkedHashTreeMap<K, V> linkedHashTreeMap) {
        super();
    }

    @Override // java.util.Iterator
    public final K next() {
        K k = (K) nextNode().getKey();
        if (k != null) {
            return k;
        }
        gha.e();
        return null;
    }
}

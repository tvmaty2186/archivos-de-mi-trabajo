package io.adjoe.joshi;

import defpackage.xla;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003J\u0015\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0096\u0002¨\u0006\u0005"}, d2 = {"io/adjoe/joshi/LinkedHashTreeMap$EntrySet$iterator$1", "Lio/adjoe/joshi/LinkedHashTreeMap$LinkedTreeMapIterator;", "", "Lio/adjoe/joshi/LinkedHashTreeMap;", "next", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LinkedHashTreeMap$EntrySet$iterator$1<K, V> extends LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>> {
    public LinkedHashTreeMap$EntrySet$iterator$1(LinkedHashTreeMap<K, V> linkedHashTreeMap) {
        super();
    }

    @Override // java.util.Iterator
    @NotNull
    public final Map.Entry<K, V> next() {
        LinkedHashTreeMap.Node<K, V> nodeNextNode = nextNode();
        xla.d(nodeNextNode);
        return nodeNextNode;
    }
}

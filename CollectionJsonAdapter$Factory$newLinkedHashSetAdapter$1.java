package io.adjoe.joshi;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\u0016¨\u0006\u0004"}, d2 = {"io/adjoe/joshi/CollectionJsonAdapter$Factory$newLinkedHashSetAdapter$1", "Lio/adjoe/joshi/CollectionJsonAdapter;", "", "newCollection", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CollectionJsonAdapter$Factory$newLinkedHashSetAdapter$1<T> extends CollectionJsonAdapter<Set<T>, T> {
    public CollectionJsonAdapter$Factory$newLinkedHashSetAdapter$1(JsonAdapter<T> jsonAdapter) {
        super(jsonAdapter, null);
    }

    @Override // io.adjoe.joshi.CollectionJsonAdapter
    public final Collection newCollection() {
        return new LinkedHashSet();
    }

    @Override // io.adjoe.joshi.CollectionJsonAdapter
    @NotNull
    public final Set<T> newCollection() {
        return new LinkedHashSet();
    }
}

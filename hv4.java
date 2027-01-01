package defpackage;

import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.r0;
import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hv4 extends r0 {
    @Override // com.google.common.collect.r0
    public final r0 d(Object obj, Object obj2) {
        super.d(obj, obj2);
        return this;
    }

    public final ImmutableListMultimap f() {
        AbstractMap abstractMap = this.a;
        return abstractMap == null ? ImmutableListMultimap.of() : ImmutableListMultimap.fromMapBuilderEntries(abstractMap.entrySet(), null);
    }

    public final void g(Object obj, Object obj2) {
        super.d(obj, obj2);
    }
}

package defpackage;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.r0;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tv4 extends r0 {
    @Override // com.google.common.collect.r0
    public final int b(Iterable iterable) {
        if (iterable instanceof Set) {
            return Math.max(4, ((Set) iterable).size());
        }
        return 4;
    }

    @Override // com.google.common.collect.r0
    public final yu4 c(int i2) {
        return ImmutableSet.builderWithExpectedSize(i2);
    }

    @Override // com.google.common.collect.r0
    public final r0 d(Object obj, Object obj2) {
        super.d(obj, obj2);
        return this;
    }

    public final ImmutableSetMultimap f() {
        AbstractMap abstractMap = this.a;
        return abstractMap == null ? ImmutableSetMultimap.of() : ImmutableSetMultimap.fromMapBuilderEntries(abstractMap.entrySet(), null);
    }

    public final void g(Object obj, Object obj2) {
        super.d(obj, obj2);
    }
}

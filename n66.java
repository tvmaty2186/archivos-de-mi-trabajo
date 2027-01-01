package defpackage;

import com.google.common.collect.MapMakerInternalMap;
import com.google.common.collect.i1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n66 extends i1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3706i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n66(MapMakerInternalMap mapMakerInternalMap, int i2) {
        super(mapMakerInternalMap);
        this.f3706i = i2;
    }

    @Override // com.google.common.collect.i1, java.util.Iterator
    public Object next() {
        switch (this.f3706i) {
            case 1:
                return c().a;
            case 2:
                return c().b;
            default:
                return super.next();
        }
    }
}

package io.bidmachine.analytics.internal.D;

import com.explorestack.protobuf.BytesValue;
import io.bidmachine.analytics.internal.I.g;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements io.bidmachine.analytics.internal.C.a.InterfaceC0416a {
    private final io.bidmachine.analytics.internal.s.b a;

    public b(io.bidmachine.analytics.internal.s.b bVar) {
        this.a = bVar;
    }

    @Override // io.bidmachine.analytics.internal.C.a.InterfaceC0416a
    public BytesValue a(io.bidmachine.analytics.internal.g.e.a aVar) throws io.bidmachine.analytics.internal.p008g.b {
        List listB = this.a.b();
        if (listB == null) {
            throw new io.bidmachine.analytics.internal.p008g.b("List is null");
        }
        if (listB.isEmpty()) {
            throw new io.bidmachine.analytics.internal.p008g.b("List is empty");
        }
        if (listB.size() >= this.a.a()) {
            return io.bidmachine.analytics.internal.I.d.b(g.a(listB).toString());
        }
        throw new io.bidmachine.analytics.internal.p008g.b("List size less then limit for send");
    }
}

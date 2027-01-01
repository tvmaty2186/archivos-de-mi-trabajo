package io.bidmachine.analytics.internal.D;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import defpackage.l57;
import io.bidmachine.analytics.internal.u.g;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e implements io.bidmachine.analytics.internal.C.a.InterfaceC0416a {
    private final g a;

    public e(g gVar) {
        this.a = gVar;
    }

    @Override // io.bidmachine.analytics.internal.C.a.InterfaceC0416a
    public BytesValue a(io.bidmachine.analytics.internal.g.e.a aVar) throws FileNotFoundException {
        io.bidmachine.analytics.internal.u.a aVarA = this.a.a();
        if (aVarA == null) {
            l57.r("No data received yet");
            return null;
        }
        if (!aVarA.f()) {
            return BytesValue.newBuilder().setValue(ByteString.readFrom(new ByteArrayInputStream(aVarA.toString().getBytes(Charsets.UTF_8)))).build();
        }
        l57.r("Empty data");
        return null;
    }
}

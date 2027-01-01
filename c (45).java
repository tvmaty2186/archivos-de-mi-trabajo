package io.bidmachine.analytics.internal.D;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import defpackage.j2b;
import defpackage.l8c;
import io.bidmachine.analytics.internal.I.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements io.bidmachine.analytics.internal.C.a.InterfaceC0416a {
    private final File a;

    public c(File file) {
        this.a = file;
    }

    @Override // io.bidmachine.analytics.internal.C.a.InterfaceC0416a
    public BytesValue a(io.bidmachine.analytics.internal.g.e.a aVar) throws IOException {
        if (!(aVar instanceof io.bidmachine.analytics.internal.g.e.a.C0428a)) {
            j2b.h("Check failed.");
            return null;
        }
        BytesValue.Builder builderNewBuilder = BytesValue.newBuilder();
        FileInputStream fileInputStream = new FileInputStream(new File(this.a, g.b(((io.bidmachine.analytics.internal.g.e.a.C0428a) aVar).a())));
        try {
            ByteString from = ByteString.readFrom(fileInputStream);
            fileInputStream.close();
            return builderNewBuilder.setValue(from).build();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(fileInputStream, th);
                throw th2;
            }
        }
    }
}

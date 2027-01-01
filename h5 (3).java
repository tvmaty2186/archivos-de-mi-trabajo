package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h5 extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
    public final void a(List list) {
        copyOnWrite();
        i5.a((i5) this.instance, list);
    }

    public final void b(long j) {
        copyOnWrite();
        i5.b((i5) this.instance, j);
    }

    public final void c(String str) {
        copyOnWrite();
        i5.c((i5) this.instance, str);
    }
}

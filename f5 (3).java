package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f5 extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
    public final void a(List list) {
        copyOnWrite();
        g5.a((g5) this.instance, list);
    }

    public final void b(int i2) {
        copyOnWrite();
        g5.b((g5) this.instance, i2);
    }

    public final void c(String str) {
        copyOnWrite();
        g5.c((g5) this.instance, str);
    }
}

package com.moloco.sdk;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p1 extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
    public final void a(ByteString byteString) {
        copyOnWrite();
        q1.a((q1) this.instance, byteString);
    }

    public final void b(ByteString byteString) {
        copyOnWrite();
        q1.b((q1) this.instance, byteString);
    }
}

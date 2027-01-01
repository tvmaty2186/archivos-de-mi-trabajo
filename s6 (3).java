package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s6 extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
    public final void a(String str) {
        copyOnWrite();
        v6.a((v6) this.instance, str);
    }

    public final void b(UserIntent$UserAdInteractionExt$Network$ConnectionType userIntent$UserAdInteractionExt$Network$ConnectionType) {
        copyOnWrite();
        v6.b((v6) this.instance, userIntent$UserAdInteractionExt$Network$ConnectionType);
    }
}

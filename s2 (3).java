package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s2 extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
    public final void a(int i2) {
        copyOnWrite();
        v2.a((v2) this.instance, i2);
    }

    public final void b(int i2) {
        copyOnWrite();
        v2.b((v2) this.instance, i2);
    }

    public final void c(boolean z) {
        copyOnWrite();
        v2.c((v2) this.instance, z);
    }

    public final void d(BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType) {
        copyOnWrite();
        v2.d((v2) this.instance, bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType);
    }
}

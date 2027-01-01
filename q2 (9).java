package com.explorestack.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class q2 extends v2 {
    public final /* synthetic */ Message b;
    public final /* synthetic */ String c;

    public q2(Message message, String str) {
        this.b = message;
        this.c = str;
    }

    @Override // com.explorestack.protobuf.v2
    public final Descriptors.FieldDescriptor a() {
        return this.b.getDescriptorForType().findFieldByName(this.c);
    }
}

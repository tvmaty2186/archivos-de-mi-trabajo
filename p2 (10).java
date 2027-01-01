package com.explorestack.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class p2 extends v2 {
    public final /* synthetic */ Message b;
    public final /* synthetic */ int c;

    public p2(Message message, int i2) {
        this.b = message;
        this.c = i2;
    }

    @Override // com.explorestack.protobuf.v2
    public final Descriptors.FieldDescriptor a() {
        return this.b.getDescriptorForType().getExtensions().get(this.c);
    }
}

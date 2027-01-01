package com.explorestack.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class o2 implements u2 {
    public final /* synthetic */ AbstractMessage.BuilderParent a;

    public o2(AbstractMessage.BuilderParent builderParent) {
        this.a = builderParent;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
    public final void markDirty() {
        this.a.markDirty();
    }
}

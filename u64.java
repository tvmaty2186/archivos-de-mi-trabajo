package defpackage;

import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u64 implements e3 {
    public final /* synthetic */ d3 a;

    public u64(d3 d3Var) {
        this.a = d3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
    public final void markDirty() {
        this.a.onChanged();
    }
}

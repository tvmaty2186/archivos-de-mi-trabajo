package defpackage;

import io.bidmachine.protobuf.rendering.Rendering;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class rf implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rendering.Phase.ViewComponent.Layout.Constraint.Anchor b;

    public /* synthetic */ rf(Rendering.Phase.ViewComponent.Layout.Constraint.Anchor anchor, int i2) {
        this.a = i2;
        this.b = anchor;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        Rendering.Phase.ViewComponent.Layout.Constraint.Anchor anchor = this.b;
        switch (i2) {
            case 0:
                return "Unsupported SourceAnchor - " + anchor;
            default:
                return "Unsupported Anchor for SideType - " + anchor.name();
        }
    }
}

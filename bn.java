package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bn implements fn {
    public final xm a;
    public final xm b;

    public bn(xm xmVar, xm xmVar2) {
        this.a = xmVar;
        this.b = xmVar2;
    }

    @Override // defpackage.fn
    public final re0 c() {
        return new ss9(this.a.c(), this.b.c());
    }

    @Override // defpackage.fn
    public final List i() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.fn
    public final boolean k() {
        return this.a.k() && this.b.k();
    }
}

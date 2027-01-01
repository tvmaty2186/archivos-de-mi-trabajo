package androidx.compose.runtime;

import defpackage.abc;
import defpackage.sr8;
import defpackage.uq1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements sr8 {
    public final uq1 a;

    public f(uq1 uq1Var) {
        this.a = uq1Var;
    }

    @Override // defpackage.sr8
    public final void c() {
        abc.m(this.a, new LeftCompositionCancellationException());
    }

    @Override // defpackage.sr8
    public final void d() {
        abc.m(this.a, new LeftCompositionCancellationException());
    }

    @Override // defpackage.sr8
    public final void a() {
    }
}

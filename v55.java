package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class v55 extends fi5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f4354h;

    public v55(Function1 function1) {
        this.f4354h = function1;
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return false;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) {
        this.f4354h.invoke(th);
    }
}

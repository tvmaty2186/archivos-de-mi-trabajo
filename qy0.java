package defpackage;

import androidx.concurrent.futures.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qy0 extends w2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ry0 f3997h;

    public qy0(ry0 ry0Var) {
        this.f3997h = ry0Var;
    }

    @Override // defpackage.w2
    public final String h() {
        b bVar = (b) this.f3997h.a.get();
        if (bVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return v10.f(bVar.a, "]", new StringBuilder("tag=["));
    }
}

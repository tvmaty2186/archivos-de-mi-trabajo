package defpackage;

import kotlinx.coroutines.d;
import kotlinx.coroutines.selects.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ni5 extends fi5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final pa9 f3723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f3724i;

    public ni5(d dVar, pa9 pa9Var) {
        this.f3724i = dVar;
        this.f3723h = pa9Var;
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return false;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) {
        d dVar = this.f3724i;
        Object objV = dVar.V();
        if (!(objV instanceof sj1)) {
            objV = ki1.R(objV);
        }
        ((a) this.f3723h).i(dVar, objV);
    }
}

package defpackage;

import kotlin.Result;
import kotlin.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class tx8 extends fi5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ki5 f4240h;

    public tx8(ki5 ki5Var) {
        this.f4240h = ki5Var;
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return false;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) {
        Object objV = n().V();
        boolean z = objV instanceof sj1;
        ki5 ki5Var = this.f4240h;
        if (z) {
            px8 px8Var = Result.Companion;
            ki5Var.resumeWith(Result.m806constructorimpl(b.a(((sj1) objV).a)));
        } else {
            px8 px8Var2 = Result.Companion;
            ki5Var.resumeWith(Result.m806constructorimpl(ki1.R(objV)));
        }
    }
}

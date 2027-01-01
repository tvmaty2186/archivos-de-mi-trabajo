package defpackage;

import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ux8 extends fi5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zz0 f4326h;

    public ux8(zz0 zz0Var) {
        this.f4326h = zz0Var;
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return false;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) {
        px8 px8Var = Result.Companion;
        this.f4326h.resumeWith(Result.m806constructorimpl(Unit.a));
    }
}

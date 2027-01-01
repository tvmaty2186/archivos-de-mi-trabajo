package defpackage;

import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d61 extends fi5 implements c61 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f2592h;

    public d61(d dVar) {
        this.f2592h = dVar;
    }

    @Override // defpackage.c61
    public final boolean a(Throwable th) {
        return n().I(th);
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return true;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) {
        this.f2592h.D(n());
    }
}

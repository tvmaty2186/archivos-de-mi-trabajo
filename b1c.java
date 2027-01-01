package defpackage;

import io.bidmachine.rendering.internal.d;
import io.bidmachine.rendering.internal.state.a;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b1c implements ws1, yxb {
    public final f2c a;
    public final CoroutineContext b;

    public b1c(f2c f2cVar, d dVar) {
        f2cVar.getClass();
        dVar.getClass();
        this.a = f2cVar;
        this.b = f.plus(rv.b(), (ns1) dVar.f.getValue());
        if (f2cVar.f.get()) {
            abc.m(this, null);
        } else {
            if (f2cVar.f.get()) {
                return;
            }
            synchronized (f2cVar.q) {
                f2cVar.q.add(this);
            }
        }
    }

    @Override // defpackage.yxb
    public final void a(f2c f2cVar, a.EnumC0481a enumC0481a) {
        enumC0481a.getClass();
        if (enumC0481a == a.EnumC0481a.Destroyed && Intrinsics.b(this.a, f2cVar)) {
            abc.m(this, null);
            synchronized (f2cVar.q) {
                f2cVar.q.remove(this);
            }
        }
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return this.b;
    }
}

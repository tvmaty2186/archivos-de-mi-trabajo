package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.node.f;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i3a implements za0, xe2, Continuation {
    public final zz0 a;
    public final /* synthetic */ c b;
    public zz0 c;
    public PointerEventPass d = PointerEventPass.Main;
    public final EmptyCoroutineContext e = EmptyCoroutineContext.INSTANCE;
    public final /* synthetic */ c f;

    public i3a(c cVar, zz0 zz0Var) {
        this.f = cVar;
        this.a = zz0Var;
        this.b = cVar;
    }

    @Override // defpackage.xe2
    public final int B(float f) {
        return this.b.d.B(f);
    }

    @Override // defpackage.xe2
    public final float C(long j) {
        return this.b.d.C(j);
    }

    @Override // defpackage.xe2
    public final float G(float f) {
        return this.b.d.G(f);
    }

    public final Object b(PointerEventPass pointerEventPass, BaseContinuationImpl baseContinuationImpl) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(baseContinuationImpl));
        zz0Var.v();
        this.d = pointerEventPass;
        this.c = zz0Var;
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(baseContinuationImpl);
        }
        return objS;
    }

    public final long d() {
        c cVar = this.f;
        long jT = cVar.d.t(cVar.c.a());
        no5 no5Var = cVar.a;
        long j = no5Var != null ? ((f) no5Var).c : 0L;
        return bxb.b(Math.max(0.0f, mm9.d(jT) - ((int) (j >> 32))) / 2.0f, Math.max(0.0f, mm9.b(jT) - ((int) (j & 4294967295L))) / 2.0f);
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.e;
    }

    @Override // defpackage.xe2
    public final float getDensity() {
        return this.b.d.getDensity();
    }

    @Override // defpackage.xe2
    public final float getFontScale() {
        return this.b.d.getFontScale();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        c cVar = this.f;
        synchronized (cVar.f) {
            cVar.f.k(this);
            Unit unit = Unit.a;
        }
        this.a.resumeWith(obj);
    }

    @Override // defpackage.xe2
    public final long t(long j) {
        return this.b.d.t(j);
    }
}

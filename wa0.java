package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wa0 extends fi5 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(wa0.class, Object.class, "_disposer$volatile");
    public static final /* synthetic */ long l = cy5.a.objectFieldOffset(wa0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zz0 f4473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dx2 f4474i;
    public final /* synthetic */ ya0 j;

    public wa0(ya0 ya0Var, zz0 zz0Var) {
        this.j = ya0Var;
        this.f4473h = zz0Var;
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return false;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) throws DispatchException {
        zz0 zz0Var = this.f4473h;
        if (th != null) {
            ra2 ra2VarJ = zz0Var.J(new sj1(th), null);
            if (ra2VarJ != null) {
                zz0Var.q(ra2VarJ);
                xa0 xa0VarR = r();
                if (xa0VarR != null) {
                    xa0VarR.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ya0.b;
        ya0 ya0Var = this.j;
        if (atomicIntegerFieldUpdater.decrementAndGet(ya0Var) == 0) {
            mc2[] mc2VarArr = ya0Var.a;
            ArrayList arrayList = new ArrayList(mc2VarArr.length);
            for (mc2 mc2Var : mc2VarArr) {
                arrayList.add(mc2Var.k());
            }
            zz0Var.resumeWith(Result.m806constructorimpl(arrayList));
        }
    }

    public final xa0 r() {
        k.getClass();
        return (xa0) cy5.a.getObjectVolatile(this, l);
    }

    public final void s(xa0 xa0Var) {
        k.getClass();
        cy5.a.putObjectVolatile(this, l, xa0Var);
    }
}

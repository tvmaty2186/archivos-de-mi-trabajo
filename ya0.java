package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.c;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ya0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ya0.class, "notCompletedCount$volatile");
    public final mc2[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public ya0(mc2[] mc2VarArr) {
        this.a = mc2VarArr;
        this.notCompletedCount$volatile = mc2VarArr.length;
    }

    public final Object a(ContinuationImpl continuationImpl) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        zz0Var.v();
        xh5[] xh5VarArr = this.a;
        int length = xh5VarArr.length;
        wa0[] wa0VarArr = new wa0[length];
        for (int i2 = 0; i2 < length; i2++) {
            xh5 xh5Var = xh5VarArr[i2];
            ((d) xh5Var).start();
            wa0 wa0Var = new wa0(this, zz0Var);
            wa0Var.f4474i = c.g(xh5Var, wa0Var);
            Unit unit = Unit.a;
            wa0VarArr[i2] = wa0Var;
        }
        xa0 xa0Var = new xa0(wa0VarArr);
        for (int i3 = 0; i3 < length; i3++) {
            wa0VarArr[i3].s(xa0Var);
        }
        if (zz0Var.t() instanceof g67) {
            zz0Var.z(xa0Var);
        } else {
            xa0Var.b();
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objS;
    }
}

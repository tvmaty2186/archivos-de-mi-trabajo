package defpackage;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.d;
import kotlinx.coroutines.selects.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class oa9 {
    public final d a;
    public final u44 b;
    public final u44 c;
    public final SuspendLambda d;
    public Object e;
    public int f = -1;
    public final /* synthetic */ a g;

    public oa9(a aVar, d dVar, u44 u44Var, u44 u44Var2, SuspendLambda suspendLambda) {
        this.g = aVar;
        this.a = dVar;
        this.b = u44Var;
        this.c = u44Var2;
        this.d = suspendLambda;
    }

    public final void a() {
        Object obj = this.e;
        if (obj instanceof ca9) {
            ((ca9) obj).k(this.f, this.g.a);
            return;
        }
        dx2 dx2Var = obj instanceof dx2 ? (dx2) obj : null;
        if (dx2Var != null) {
            dx2Var.dispose();
        }
    }
}

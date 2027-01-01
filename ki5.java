package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ki5 extends zz0 {
    public final d k;

    public ki5(d dVar, Continuation continuation) {
        super(1, continuation);
        this.k = dVar;
    }

    @Override // defpackage.zz0
    public final String C() {
        return "AwaitContinuation";
    }

    @Override // defpackage.zz0
    public final Throwable o(d dVar) {
        Throwable thD;
        Object objV = this.k.V();
        if (!(objV instanceof mi5) || (thD = ((mi5) objV).d()) == null) {
            return objV instanceof sj1 ? ((sj1) objV).a : dVar.Z();
        }
        return thD;
    }
}

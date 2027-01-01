package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d;
import kotlinx.coroutines.internal.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fi5 extends a implements dx2, yw4 {
    public d g;

    @Override // defpackage.yw4
    public final z57 b() {
        return null;
    }

    @Override // defpackage.dx2
    public final void dispose() {
        Object objV;
        Object objI;
        a aVar;
        d dVarN = n();
        do {
            objV = dVarN.V();
            if (!(objV instanceof fi5)) {
                if (!(objV instanceof yw4) || ((yw4) objV).b() == null) {
                    return;
                }
                do {
                    objI = i();
                    if (objI instanceof fs8) {
                        return;
                    }
                    if (objI == this) {
                        return;
                    } else {
                        objI.getClass();
                        aVar = (a) objI;
                    }
                } while (!jl5.z(a.a, this, objI, aVar.m()));
                aVar.f();
                return;
            }
            if (objV != this) {
                return;
            }
        } while (!do3.A(d.a, dVarN, (fi5) objV));
    }

    public xh5 getParent() {
        return n();
    }

    @Override // defpackage.yw4
    public final boolean isActive() {
        return true;
    }

    public final d n() {
        d dVar = this.g;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.h("job");
        throw null;
    }

    public abstract boolean p();

    public abstract void q(Throwable th);

    @Override // kotlinx.coroutines.internal.a
    public final String toString() {
        return getClass().getSimpleName() + '@' + r32.p(this) + "[job@" + r32.p(n()) + ']';
    }
}

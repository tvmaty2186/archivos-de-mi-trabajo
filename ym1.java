package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ym1 extends a {
    public final BufferOverflow p;

    public ym1(int i2, BufferOverflow bufferOverflow) {
        super(i2);
        this.p = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            gx8.l("This implementation does not support suspension for senders, use ", wq8.a(a.class).getSimpleName(), " instead");
            throw null;
        }
        if (i2 >= 1) {
            return;
        }
        gha.i(ij6.k(i2, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    @Override // kotlinx.coroutines.channels.a
    public final boolean D() {
        return this.p == BufferOverflow.DROP_OLDEST;
    }

    public final Object S(Object obj, boolean z) {
        if (this.p != BufferOverflow.DROP_LATEST) {
            return O(obj);
        }
        Object objF = super.f(obj);
        return (!(objF instanceof s41) || (objF instanceof r41)) ? objF : Unit.a;
    }

    @Override // kotlinx.coroutines.channels.a, defpackage.fb9
    public final Object f(Object obj) {
        return S(obj, false);
    }

    @Override // kotlinx.coroutines.channels.a, defpackage.fb9
    public final Object x(Object obj, Continuation continuation) throws Throwable {
        if (S(obj, true) instanceof r41) {
            throw w();
        }
        return Unit.a;
    }
}

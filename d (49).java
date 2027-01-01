package androidx.room.coroutines;

import defpackage.fn1;
import defpackage.g29;
import defpackage.h29;
import defpackage.ki1;
import defpackage.l25;
import defpackage.ql7;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements fn1 {
    public final h29 a;
    public final String b;
    public final Function2 c;
    public final Lazy d = kotlin.a.b(new l25(this, 16));

    public d(h29 h29Var, String str, Function2 function2) {
        this.a = h29Var;
        this.b = str;
        this.c = function2;
    }

    @Override // defpackage.fn1
    public final Object X(boolean z, Function2 function2, Continuation continuation) {
        ql7 ql7Var = (ql7) continuation.getContext().get(ql7.b);
        c cVar = ql7Var != null ? ql7Var.a : null;
        if (cVar != null) {
            return function2.invoke(cVar, continuation);
        }
        c cVar2 = new c(this.c, (g29) this.d.getValue());
        return ki1.S(new ql7(cVar2), new PassthroughConnectionPool$useConnection$2(function2, cVar2, null), continuation);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        Lazy lazy = this.d;
        if (lazy.isInitialized()) {
            ((g29) lazy.getValue()).close();
        }
    }
}
